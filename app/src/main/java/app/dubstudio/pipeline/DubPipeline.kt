package app.dubstudio.pipeline

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.io.RandomAccessFile
import kotlin.coroutines.coroutineContext

/**
 * The whole dub, entirely on the phone:
 * extract -> transcribe (Whisper) -> translate (ML Kit) -> speak (Piper) -> timeline.
 *
 * Internet is used only to download the models the first time. After that the
 * app works with no network, no account and no per-use cost.
 *
 * Rules this pipeline follows, because they are exactly what breaks long dubs
 * on a phone: one 12 s window in memory at a time, free space checked up front
 * with a real number, progress reported before every stage, and the work runs
 * in a foreground service instead of a screen's coroutine scope.
 */
class DubPipeline(
    private val context: Context,
    private val source: File,
    private val voice: VoiceOption,
    private val sourceLang: String,
    private val output: File,
    private val onProgress: suspend (String, Int) -> Unit,
) {

    suspend fun run(): File = withContext(Dispatchers.Default) {
        val store = ModelStore(context)
        val manifest = store.manifest()

        onProgress("Models check", 1)
        store.ensure(manifest.asrUrl, manifest.asrDir) { p ->
            onProgress("Speech model download", 1 + p / 5)
        }
        store.ensure(voice.url, voice.dir) { p ->
            onProgress("Voice model download", 21 + p / 5)
        }

        onProgress("Audio nikaal raha hoon", 44)
        val pcm = File(context.cacheDir, "source-${System.currentTimeMillis()}.pcm")
        val extractor = AudioExtractor(source)
        val info = extractor.probe()
        val durationSec = (info.durationUs / 1_000_000.0).coerceAtLeast(0.1)

        // 16 kHz 16-bit input + output WAV + a safety margin, checked up front.
        val needed = (durationSec * AudioExtractor.SAMPLE_RATE * 2).toLong() +
            (durationSec * 22050 * 2).toLong() + 200L * 1024 * 1024
        if (context.cacheDir.usableSpace < needed) {
            throw IllegalStateException(
                "Jagah kam hai: is file ke liye kam se kam ${needed / 1024 / 1024} MB khali chahiye"
            )
        }

        val frames = try {
            extractor.decodeToPcm(pcm)
        } catch (e: Throwable) {
            pcm.delete()
            throw e
        }

        val asrFiles = store.resolveAsr(manifest)
            ?: throw IllegalStateException("Speech model adhoora hai - delete karke dobara download karein")
        val ttsFiles = store.resolveTts(voice)
            ?: throw IllegalStateException("Voice model adhoora hai - delete karke dobara download karein")

        onProgress("Speech model load", 48)
        val asr = WhisperAsr(asrFiles, sourceLang)
        onProgress("Voice model load", 52)
        val tts = PiperTts(ttsFiles)
        onProgress("Translation model load", 56)
        val translator = MlKitTranslator(sourceLang, voice.code)

        var writer: WavWriter? = null
        try {
            translator.prepare()

            val outRate = tts.sampleRate
            val chunkSec = 12.0
            val chunkSamples = (chunkSec * AudioExtractor.SAMPLE_RATE).toInt()
            val chunkFrames = (chunkSec * outRate).toInt()
            val fadeFrames = (0.02 * outRate).toInt().coerceAtLeast(1)
            val totalChunks = ((frames + chunkSamples - 1) / chunkSamples).toInt().coerceAtLeast(1)

            val wav = WavWriter(output, outRate)
            writer = wav

            RandomAccessFile(pcm, "r").use { raf ->
                var index = 0
                while (index < totalChunks) {
                    coroutineContext.ensureActive()
                    val samples = AudioExtractor.readChunk(raf, index, chunkSamples)
                    val buffer = FloatArray(chunkFrames)

                    if (samples.isNotEmpty()) {
                        val text = runCatching { asr.transcribe(samples) }.getOrDefault("")
                        if (text.isNotBlank()) {
                            val translated = runCatching { translator.translate(text) }.getOrNull()
                            if (!translated.isNullOrBlank()) {
                                val audio = runCatching { tts.speak(translated) }.getOrNull()
                                if (audio != null && audio.isNotEmpty()) {
                                    // Place the line at the start of its window and cut it
                                    // to the window, so later lines never drift.
                                    val n = minOf(audio.size, chunkFrames)
                                    System.arraycopy(audio, 0, buffer, 0, n)
                                    val fade = minOf(fadeFrames, n)
                                    for (i in 0 until fade) {
                                        buffer[n - 1 - i] *= i.toFloat() / fade
                                    }
                                }
                            }
                        }
                    }

                    wav.write(buffer)
                    index++
                    val percent = 60 + (38.0 * index / totalChunks).toInt().coerceIn(0, 38)
                    onProgress("Dubbed audio ($index/$totalChunks)", percent)
                }
            }

            wav.padTo((durationSec * outRate).toLong())
            onProgress("File taiyaar", 99)
            return@withContext output
        } finally {
            runCatching { translator.close() }
            runCatching { tts.close() }
            runCatching { asr.close() }
            runCatching { writer?.close() }
            pcm.delete()
        }
    }
}
