package app.dubstudio.pipeline

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

/** One TTS voice the user can dub into. */
data class VoiceOption(
    val id: String,
    val code: String,
    val label: String,
    val url: String,
    val dir: String,
)

data class ModelManifest(
    val asrUrl: String,
    val asrDir: String,
    val voices: List<VoiceOption>,
)

data class AsrFiles(val encoder: File, val decoder: File, val tokens: File)

data class TtsFiles(val model: File, val tokens: File, val dataDir: File?)

/**
 * Downloads the two model packs once and finds the files inside them.
 * File names differ between model releases, so everything is discovered by
 * pattern instead of being hard-coded.
 */
class ModelStore(private val context: Context) {

    val root: File = File(context.filesDir, "models")

    fun manifest(): ModelManifest {
        val json = context.assets.open("models.json").bufferedReader().use { it.readText() }
        val o = JSONObject(json)
        val asr = o.getJSONObject("asr")
        val arr = o.getJSONArray("voices")
        val voices = (0 until arr.length()).map { i ->
            val v = arr.getJSONObject(i)
            VoiceOption(
                id = v.getString("id"),
                code = v.getString("code"),
                label = v.getString("label"),
                url = v.getString("url"),
                dir = v.getString("dir"),
            )
        }
        return ModelManifest(
            asrUrl = asr.getString("url"),
            asrDir = asr.getString("dir"),
            voices = voices,
        )
    }

    fun voiceDir(voice: VoiceOption): File = File(root, voice.dir)

    fun resolveAsr(m: ModelManifest): AsrFiles? {
        val files = listFiles(File(root, m.asrDir))
        if (files.isEmpty()) return null
        val encoder = files
            .filter { it.name.contains("encoder") && it.name.endsWith(".onnx") }
            .sortedByDescending { it.name.contains("int8") }
            .firstOrNull() ?: return null
        val decoder = files
            .filter { it.name.contains("decoder") && it.name.endsWith(".onnx") }
            .sortedByDescending { it.name.contains("int8") }
            .firstOrNull() ?: return null
        val tokens = files.firstOrNull { it.name.endsWith("tokens.txt") } ?: return null
        return AsrFiles(encoder, decoder, tokens)
    }

    fun resolveTts(voice: VoiceOption): TtsFiles? {
        val dir = voiceDir(voice)
        val files = listFiles(dir)
        if (files.isEmpty()) return null
        val model = files
            .filter { it.name.endsWith(".onnx") }
            .sortedByDescending { it.name.contains("int8") }
            .firstOrNull() ?: return null
        val tokens = files.firstOrNull { it.name.endsWith("tokens.txt") } ?: return null
        val dataDir = dir.walkTopDown().firstOrNull { it.isDirectory && it.name == "espeak-ng-data" }
        return TtsFiles(model, tokens, dataDir)
    }

    fun voiceReady(voice: VoiceOption): Boolean = resolveTts(voice) != null

    fun asrReady(m: ModelManifest): Boolean = resolveAsr(m) != null

    /** Downloads and unpacks [url], repairing partial/corrupt folders with up to three attempts. */
    suspend fun ensure(url: String, dirName: String, onProgress: suspend (Int) -> Unit) {
        val target = File(root, dirName)
        if (isComplete(dirName)) {
            onProgress(100)
            return
        }
        withContext(Dispatchers.IO) {
            val archive = File(context.cacheDir, "model-${dirName.replace('/', '-')}.tar.bz2")
            var lastError: Throwable? = null
            for (attempt in 1..3) {
                target.deleteRecursively()
                archive.delete()
                target.mkdirs()
                try {
                    download(url, archive, onProgress)
                    extract(archive, target)
                    check(isComplete(dirName)) { "Model folder is incomplete after extraction: $dirName" }
                    archive.delete()
                    onProgress(100)
                    return@withContext
                } catch (error: CancellationException) {
                    target.deleteRecursively()
                    archive.delete()
                    throw error
                } catch (error: Throwable) {
                    lastError = error
                    target.deleteRecursively()
                    archive.delete()
                    if (attempt < 3) delay(4_000)
                }
            }
            throw IllegalStateException("Model $dirName failed after 3 attempts: ${lastError?.message}", lastError)
        }
    }

    fun isComplete(dirName: String): Boolean {
        val files = listFiles(File(root, dirName))
        if (dirName == "asr") {
            return files.any { it.name.contains("encoder") && it.name.endsWith(".onnx") } &&
                files.any { it.name.contains("decoder") && it.name.endsWith(".onnx") } &&
                files.any { it.name.endsWith("tokens.txt") }
        }
        return files.any { it.name.endsWith(".onnx") } && files.any { it.name.endsWith("tokens.txt") }
    }

    private suspend fun download(url: String, out: File, onProgress: suspend (Int) -> Unit) {
        val conn = (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = 30_000
            readTimeout = 60_000
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", "DubStudio/1.0")
        }
        try {
            if (conn.responseCode !in 200..299) {
                throw IllegalStateException("Download fail: HTTP ${conn.responseCode}")
            }
            val total = conn.contentLengthLong
            var done = 0L
            var lastHeartbeat = System.currentTimeMillis()
            conn.inputStream.use { input ->
                FileOutputStream(out).use { output ->
                    val buf = ByteArray(256 * 1024)
                    while (true) {
                        val n = input.read(buf)
                        if (n <= 0) break
                        output.write(buf, 0, n)
                        done += n
                        if (total > 0) onProgress(((done * 100) / total).toInt().coerceIn(0, 100))
                        val now = System.currentTimeMillis()
                        if (now - lastHeartbeat >= 10_000L) {
                            if (total <= 0) onProgress(0)
                            lastHeartbeat = now
                        }
                    }
                }
            }
        } finally {
            conn.disconnect()
        }
    }

    private fun extract(archive: File, target: File) {
        val rootPath = target.canonicalPath
        archive.inputStream().buffered().use { raw ->
            BZip2CompressorInputStream(raw, true).use { bz ->
                TarArchiveInputStream(bz).use { tar ->
                    while (true) {
                        val entry = tar.nextEntry ?: break
                        val name = entry.name.trimStart('/', '.')
                        if (name.isEmpty()) continue
                        val out = File(target, name)
                        // Never let an archive write outside its own folder.
                        if (!out.canonicalPath.startsWith(rootPath)) continue
                        if (entry.isDirectory) {
                            out.mkdirs()
                        } else {
                            out.parentFile?.mkdirs()
                            FileOutputStream(out).use { fos -> tar.copyTo(fos) }
                        }
                    }
                }
            }
        }
    }

    private fun listFiles(dir: File): List<File> {
        if (!dir.isDirectory) return emptyList()
        return dir.walkTopDown().filter { it.isFile }.toList()
    }
}
