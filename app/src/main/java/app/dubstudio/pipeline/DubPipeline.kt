package app.dubstudio.pipeline

import android.content.Context
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.io.RandomAccessFile
import kotlin.coroutines.coroutineContext

/** Offline pipeline: extract -> ASR -> translate -> sentence TTS -> timed WAV. */
class DubPipeline(
    private val context: Context,
    private val source: File,
    private val voice: VoiceOption,
    private val sourceLang: String,
    private val output: File,
    private val onProgress: suspend (String, Int) -> Unit,
    private val musicMixPercent: Int = 18,
    private val onLog: suspend (String) -> Unit = {},
) {
    suspend fun run(): File = withContext(Dispatchers.Default) {
        val store = ModelStore(context)
        val manifest = store.manifest()

        onProgress("1.1 Models check", 1)
        store.ensure(manifest.asrUrl, manifest.asrDir) { p ->
            onProgress("1.2 Speech model $p%", 1 + p / 5)
        }
        store.ensure(voice.url, voice.dir) { p ->
            onProgress("1.3 Voice model $p%", 21 + p / 5)
        }

        onProgress("2.1 Audio decode", 44)
        val pcm = File(context.cacheDir, "source-${System.currentTimeMillis()}.pcm")
        val extractor = AudioExtractor(source)
        val info = extractor.probe()
        val durationSec = (info.durationUs / 1_000_000.0).coerceAtLeast(0.1)

        val needed = (durationSec * AudioExtractor.SAMPLE_RATE * 2).toLong() +
            (durationSec * 22050 * 2).toLong() + 200L * 1024 * 1024
        if (context.cacheDir.usableSpace < needed) {
            throw IllegalStateException(
                "Storage low: need at least ${needed / 1024 / 1024} MB free"
            )
        }

        val frames = try {
            extractor.decodeToPcm(pcm)
        } catch (e: Throwable) {
            pcm.delete()
            throw e
        }

        val asrFiles = store.resolveAsr(manifest)
            ?: throw IllegalStateException("Speech model incomplete; remove it and download again")
        val ttsFiles = store.resolveTts(voice)
            ?: throw IllegalStateException("Voice model incomplete; remove it and download again")

        onProgress("1.2 Speech model ready", 48)
        val asr = WhisperAsr(asrFiles, sourceLang)
        onProgress("1.3 Voice ready", 52)
        val tts = PiperTts(ttsFiles)
        onProgress("1.4 Translation model", 56)
        val translator = MlKitTranslator(sourceLang, voice.code)

        var writer: WavWriter? = null
        try {
            translator.prepare()
            val outRate = tts.sampleRate
            val chunkSec = 12.0
            val chunkSamples = (chunkSec * AudioExtractor.SAMPLE_RATE).toInt()
            val nominalChunkFrames = (chunkSec * outRate).toInt()
            val totalChunks = ((frames + chunkSamples - 1) / chunkSamples).toInt().coerceAtLeast(1)
            val totalOutputFrames = (frames.toDouble() * outRate / AudioExtractor.SAMPLE_RATE).toLong()
            val wav = WavWriter(output, outRate)
            writer = wav

            RandomAccessFile(pcm, "r").use { raf ->
                for (index in 0 until totalChunks) {
                    coroutineContext.ensureActive()
                    val samples = AudioExtractor.readChunk(raf, index, chunkSamples)
                    val windowFrames = minOf(
                        nominalChunkFrames.toLong(),
                        (totalOutputFrames - index.toLong() * nominalChunkFrames).coerceAtLeast(0L),
                    ).toInt()
                    val original = AudioPostProcessor.resample(
                        samples, AudioExtractor.SAMPLE_RATE, outRate,
                    )
                    var narration = FloatArray(0)
                    var lineStatus = "silence"
                    var lastError: String? = null

                    if (samples.isNotEmpty()) {
                        // Whisper can hallucinate a phrase repeatedly over music/silence.
                        for (attempt in 1..3) {
                            try {
                                val recognized = TextCleanup.collapseRepeatedSentences(asr.transcribe(samples))
                                onLog("[asr] line ${index + 1}/$totalChunks: ${recognized.text} (${recognized.text.length} chars, ${(recognized.repeatedFraction * 100).toInt()}% repeated)")
                                if (recognized.text.isBlank()) {
                                    lineStatus = "no speech"
                                    break
                                }
                                val translatedRaw = translator.translate(recognized.text)
                                val translated = TextCleanup.collapseRepeatedSentences(translatedRaw)
                                onLog("[translate] line ${index + 1}/$totalChunks: ${translated.text} (${translated.text.length} chars, ${(translated.repeatedFraction * 100).toInt()}% repeated)")
                                if (translated.text.isBlank()) throw IllegalStateException("Translation returned empty text")

                                val rendered = ArrayList<FloatArray>()
                                val gapFrames = (outRate * 0.1).toInt()
                                val sentences = TextCleanup.sentences(translated.text)
                                for ((sentenceIndex, sentence) in sentences.withIndex()) {
                                    val spoken = tts.speak(sentence)
                                    if (spoken.isNotEmpty()) rendered += spoken
                                    if (sentenceIndex < sentences.lastIndex && gapFrames > 0) {
                                        rendered += FloatArray(gapFrames)
                                    }
                                }
                                narration = concatenate(rendered)
                                lineStatus = "spoken"
                                lastError = null
                                break
                            } catch (e: CancellationException) {
                                throw e
                            } catch (e: Exception) {
                                lastError = e.message ?: e.javaClass.simpleName
                                onLog("[retry] line ${index + 1}/$totalChunks attempt $attempt/3: $lastError")
                                if (attempt < 3) delay(4_000)
                            }
                        }
                    }

                    if (lastError != null) onLog("[line-error] ${index + 1}/$totalChunks: $lastError")
                    val fitted = AudioPostProcessor.fitDuration(narration, windowFrames)
                    val finalWindow = AudioPostProcessor.mixNormalizeAndFade(
                        narration = fitted,
                        background = if (narration.isNotEmpty()) original else FloatArray(0),
                        backgroundPercent = musicMixPercent,
                        sampleRate = outRate,
                        frameCount = windowFrames,
                    )
                    wav.write(finalWindow)
                    onLog("[voice] ${voice.label}; [tts] line ${index + 1}/$totalChunks, ${lineStatus}, ${finalWindow.size} frames")
                    val percent = 60 + (39.0 * (index + 1) / totalChunks).toInt().coerceIn(0, 39)
                    onProgress("3.${index + 1} line ${index + 1}/$totalChunks", percent)
                }
            }

            wav.padTo(totalOutputFrames)
            onProgress("9.9 Done", 100)
            return@withContext output
        } finally {
            runCatching { translator.close() }
            runCatching { tts.close() }
            runCatching { asr.close() }
            runCatching { writer?.close() }
            pcm.delete()
        }
    }

    private fun concatenate(parts: List<FloatArray>): FloatArray {
        val total = parts.sumOf { it.size }
        val output = FloatArray(total)
        var offset = 0
        for (part in parts) {
            System.arraycopy(part, 0, output, offset, part.size)
            offset += part.size
        }
        return output
    }
}
