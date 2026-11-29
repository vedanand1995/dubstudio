package app.dubstudio.pipeline

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.nio.LongBuffer

/** One OPUS-MT encoder/decoder pair. The directory is populated lazily on first prepare(). */
internal class OpusMt(private val dir: File, private val modelId: String) : AutoCloseable {
    private val env = OrtEnvironment.getEnvironment()
    private var encoder: OrtSession? = null
    private var decoder: OrtSession? = null
    private var tokenizer: MtTokenizer? = null
    private var eosId = 0L
    private var startId = 0L

    suspend fun prepare() = withContext(Dispatchers.IO) {
        dir.mkdirs()
        require(modelId.matches(Regex("[A-Za-z0-9_.-]+/[A-Za-z0-9_.-]+"))) {
            "Invalid Hugging Face model ID '$modelId'"
        }
        val base = "https://huggingface.co/$modelId/resolve/main"
        val files = listOf(
            "encoder.onnx" to "$base/onnx/encoder_model_quantized.onnx",
            "decoder.onnx" to "$base/onnx/decoder_model_quantized.onnx",
            "tokenizer.json" to "$base/tokenizer.json",
            "config.json" to "$base/config.json",
        )
        for ((name, url) in files) ensureDownloaded(url, File(dir, name))
        val tokenizerFile = File(dir, "tokenizer.json")
        val configFile = File(dir, "config.json")
        require(File(dir, "encoder.onnx").length() > 1024 && File(dir, "decoder.onnx").length() > 1024) {
            "Invalid OPUS-MT ONNX model files in ${dir.absolutePath}"
        }
        val config = JSONObject(configFile.readText())
        require(config.optString("model_type") == "marian") { "Unexpected OPUS-MT config in ${configFile.name}" }
        eosId = config.optLong("eos_token_id", 0L)
        startId = config.optLong("decoder_start_token_id", config.optLong("pad_token_id", 65000L))
        val tok = MtTokenizer(tokenizerFile.readText())
        val options = OrtSession.SessionOptions().apply { setIntraOpNumThreads(2) }
        try {
            encoder = env.createSession(File(dir, "encoder.onnx").absolutePath, options)
            decoder = env.createSession(File(dir, "decoder.onnx").absolutePath, options)
            tokenizer = tok
        } catch (t: Throwable) {
            close()
            throw IllegalStateException("Unable to open OPUS-MT model $modelId using ONNX Runtime", t)
        } finally {
            options.close()
        }
    }

    suspend fun translate(text: String): String = withContext(Dispatchers.Default) {
        val enc = encoder ?: error("OPUS-MT $modelId has not been prepared")
        val dec = decoder ?: error("OPUS-MT $modelId has not been prepared")
        val tok = tokenizer ?: error("OPUS-MT tokenizer has not been prepared")
        val ids = tok.encode(text).take(128).toLongArray()
        if (ids.isEmpty()) return@withContext ""
        val shape = longArrayOf(1, ids.size.toLong())
        OnnxTensor.createTensor(env, LongBuffer.wrap(ids), shape).use { input ->
            OnnxTensor.createTensor(env, LongBuffer.wrap(LongArray(ids.size) { 1L }), shape).use { mask ->
                val encInputs = HashMap<String, OnnxTensor>()
                for (name in enc.inputNames) when {
                    name.contains("input_ids") -> encInputs[name] = input
                    name.contains("attention_mask") -> encInputs[name] = mask
                    else -> error("Unsupported encoder input '$name' in OPUS-MT $modelId")
                }
                val hidden: OnnxTensor = enc.run(encInputs).use { result ->
                    result[0] as? OnnxTensor ?: error("Encoder did not return a tensor for $modelId")
                }
                hidden.use {
                    val generated = ArrayList<Long>()
                    var decoderIds = longArrayOf(startId)
                    repeat(60) {
                        val decShape = longArrayOf(1, decoderIds.size.toLong())
                        OnnxTensor.createTensor(env, LongBuffer.wrap(decoderIds), decShape).use { decoderInput ->
                            val inputs = HashMap<String, OnnxTensor>()
                            for (name in dec.inputNames) when {
                                name.contains("input_ids") -> inputs[name] = decoderInput
                                name.contains("encoder_hidden") -> inputs[name] = hidden
                                name.contains("encoder_attention") || name.contains("attention_mask") -> inputs[name] = mask
                                else -> error("Unsupported decoder input '$name' in OPUS-MT $modelId")
                            }
                            dec.run(inputs).use { result ->
                                val logits = result[0].value as? Array<*> ?: error("Unexpected decoder output in $modelId")
                                @Suppress("UNCHECKED_CAST")
                                val rows = (logits[0] as? Array<*>) ?: error("Unexpected decoder logits in $modelId")
                                val scores = rows[decoderIds.size - 1] as? FloatArray
                                    ?: error("Unexpected decoder score tensor in $modelId")
                                val best = scores.indices.maxByOrNull { scores[it] }?.toLong() ?: return@repeat
                                if (best == eosId) return@withContext tok.decode(generated)
                                generated += best
                                decoderIds += best
                            }
                        }
                    }
                    tok.decode(generated)
                }
            }
        }
    }

    override fun close() {
        runCatching { encoder?.close() }
        runCatching { decoder?.close() }
        encoder = null
        decoder = null
        tokenizer = null
    }

    private fun ensureDownloaded(url: String, target: File) {
        if (target.isFile && target.length() > 32) return
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, target.name + ".part")
        part.delete()
        val connection = (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = 30_000
            readTimeout = 120_000
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", "DubStudio/1.0")
        }
        try {
            check(connection.responseCode in 200..299) { "Download failed for $url: HTTP ${connection.responseCode}" }
            connection.inputStream.use { input -> part.outputStream().buffered().use(input::copyTo) }
            check(part.length() > 32) { "Downloaded file is empty or truncated: $url" }
            check(part.renameTo(target)) { "Could not commit downloaded file ${target.absolutePath}" }
        } finally {
            connection.disconnect()
            part.delete()
        }
    }
}
