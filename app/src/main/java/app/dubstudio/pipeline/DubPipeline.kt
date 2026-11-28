package app.dubstudio.pipeline

import android.content.Context
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.RandomAccessFile
import kotlin.coroutines.coroutineContext

/** Offline pipeline: extract -> ASR -> translate -> sentence TTS -> timed, resumable WAV. */
class DubPipeline(
    private val context: Context,
    private val source: File,
    private val voice: VoiceOption,
    private val sourceLang: String,
    private val output: File,
    private val onProgress: suspend (String, Int) -> Unit,
    private val musicMixPercent: Int = 18,
    private val onLog: suspend (String) -> Unit = {},
    private val femaleVoice: VoiceOption? = null,
    private val pcmFile: File = File(context.filesDir, "dubstudio-source.pcm"),
    private val startChunk: Int = 0,
    private val onCheckpoint: suspend (chunksDone: Int, totalChunks: Int, attempts: Int, lastError: String?) -> Unit = { _, _, _, _ -> },
    private val onTranscript: suspend (chunkIndex: Int, startMs: Long, endMs: Long, text: String) -> Unit = { _, _, _, _ -> },
) {
    suspend fun run(): File = withContext(Dispatchers.Default) {
        val store = ModelStore(context)
        val manifest = store.manifest()
        val female = femaleVoice ?: voice

        onProgress("1.1 Models check", 1)
        store.ensure(manifest.asrUrl, manifest.asrDir) { p ->
            onProgress("1.2 Speech model $p%", 1 + p / 5)
        }
        store.ensure(voice.url, voice.dir) { p ->
            onProgress("1.3 Male voice model $p%", 21 + p / 5)
        }
        if (female.id != voice.id) {
            store.ensure(female.url, female.dir) { p ->
                onProgress("1.3 Female voice model $p%", 21 + p / 5)
            }
        }

        val asrFiles = store.resolveAsr(manifest)
            ?: throw IllegalStateException("Speech model incomplete; remove it and download again")
        val ttsFiles = store.resolveTts(voice)
            ?: throw IllegalStateException("Voice model incomplete; remove it and download again")
        val femaleFiles = if (female.id == voice.id) ttsFiles else store.resolveTts(female)
            ?: throw IllegalStateException("Female voice model incomplete; remove it and download again")

        val extractor = AudioExtractor(source)
        val info = extractor.probe()
        val durationSec = (info.durationUs / 1_000_000.0).coerceAtLeast(0.1)
        val needed = (durationSec * AudioExtractor.SAMPLE_RATE * 2).toLong() +
            (durationSec * 24_000 * 2).toLong() + 200L * 1024 * 1024
        val storageDir = pcmFile.parentFile ?: context.filesDir
        if (storageDir.usableSpace < needed) {
            throw IllegalStateException("Storage low: need at least ${needed / 1024 / 1024} MB free")
        }

        onProgress("2.1 Audio decode", 44)
        pcmFile.parentFile?.mkdirs()
        val pcmMarker = File(pcmFile.parentFile, pcmFile.name + ".complete")
        val frames: Long = if (pcmMarker.isFile && pcmFile.isFile && pcmFile.length() % 2L == 0L) {
            pcmFile.length() / 2L
        } else {
            pcmMarker.delete()
            pcmFile.delete()
            val decodedFrames: Long = try {
                extractor.decodeToPcm(pcmFile)
            } catch (e: Throwable) {
                pcmFile.delete()
                throw e
            }
            check(pcmFile.isFile && pcmFile.length() == decodedFrames.toLong() * 2L) {
                "Decoded PCM file size did not match its frame count"
            }
            pcmMarker.writeText("$decodedFrames")
            decodedFrames
        }

        val asr = WhisperAsr(asrFiles, sourceLang)
        val maleTts = PiperTts(ttsFiles)
        val femaleTts = if (female.id == voice.id) maleTts else PiperTts(femaleFiles)
        val targetCode = voice.code
        val mlKit = MlKitTranslator(context, sourceLang, targetCode)
        var translator: Translator = mlKit
        var writer: WavWriter? = null
        var completed = false
        try {
            onProgress("1.4 Translation model", 56)
            try {
                prepareWithHeartbeat("ML Kit translation") { mlKit.prepare() }
            } catch (e: CancellationException) {
                throw e
            } catch (mlError: Exception) {
                runCatching { mlKit.close() }
                if (targetCode != "hi") {
                    throw IllegalStateException(
                        "ML Kit translation model could not be downloaded (${mlError.message}). OPUS-MT fallback currently targets Hindi only.",
                        mlError,
                    )
                }
                onLog("[translate] ML Kit failed: ${mlError.message}; OPUS-MT fallback will be used")
                val fallback = OfflineTranslator(File(store.root, "opus-mt"), sourceLang, targetCode)
                prepareWithHeartbeat("OPUS-MT fallback") { fallback.prepare() }
                translator = fallback
            }

            val outRate = maleTts.sampleRate
            val chunkSec = 12.0
            val chunkSamples = (chunkSec * AudioExtractor.SAMPLE_RATE).toInt()
            val nominalChunkFrames = (chunkSec * outRate).toInt()
            val totalChunks = ((frames + chunkSamples.toLong() - 1L) / chunkSamples.toLong())
                .coerceAtLeast(1L).coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
            val totalOutputFrames = (frames.toDouble() * outRate / AudioExtractor.SAMPLE_RATE).toLong()
            val resumeIndex = startChunk.coerceIn(0, totalChunks)
            val resumeFrames = minOf(resumeIndex.toLong() * nominalChunkFrames, totalOutputFrames)
            output.parentFile?.mkdirs()
            val wav = WavWriter(output, outRate, resumeFrames)
            writer = wav
            var attemptsTotal = 0
            var mostRecentError: String? = null

            RandomAccessFile(pcmFile, "r").use { raf ->
                for (index in resumeIndex until totalChunks) {
                    coroutineContext.ensureActive()
                    val samples = AudioExtractor.readChunk(raf, index, chunkSamples)
                    val windowFrames = minOf(
                        nominalChunkFrames.toLong(),
                        (totalOutputFrames - index.toLong() * nominalChunkFrames).coerceAtLeast(0L),
                    ).toInt()
                    val original = AudioPostProcessor.resample(samples, AudioExtractor.SAMPLE_RATE, outRate)
                    var narration = FloatArray(0)
                    var lineStatus = "silence"
                    var lastError: String? = null
                    val startMs = index.toLong() * 12_000L
                    val endMs = minOf(startMs + 12_000L, (info.durationUs / 1_000L))

                    if (samples.isNotEmpty()) {
                        for (attempt in 1..3) {
                            attemptsTotal++
                            try {
                                val recognized = TextCleanup.collapseRepeatedSentences(asr.transcribe(samples))
                                onLog("[asr] line ${index + 1}/$totalChunks: \"${recognized.text}\" (${recognized.text.length} chars, ${(recognized.repeatedFraction * 100).toInt()}% repeated)")
                                onTranscript(index, startMs, endMs, recognized.text)
                                if (recognized.text.isBlank()) {
                                    lineStatus = "no speech"
                                    break
                                }
                                val translatedRaw = translator.translate(recognized.text)
                                val translated = TextCleanup.collapseRepeatedSentences(translatedRaw)
                                onLog("[translate] line ${index + 1}/$totalChunks: \"${translated.text}\" (${translated.text.length} chars, ${(translated.repeatedFraction * 100).toInt()}% repeated)")
                                if (translated.text.isBlank()) throw IllegalStateException("Translation returned empty text")

                                val femaleLine = SpeechPitchEstimator.isFemale(samples)
                                val chosenTts = if (femaleLine) femaleTts else maleTts
                                val pitch = SpeechPitchEstimator.estimateHz(samples)
                                onLog("[voice] ${if (femaleLine) "mahila" else "purush"} (${pitch?.let { "%.0f Hz".format(it) } ?: "pitch unavailable"}); target=${if (femaleLine) female.label else voice.label}")
                                val rendered = ArrayList<FloatArray>()
                                val gapFrames = (outRate * 0.1).toInt()
                                val sentences = TextCleanup.sentences(translated.text)
                                for ((sentenceIndex, sentence) in sentences.withIndex()) {
                                    var spoken = chosenTts.speak(sentence)
                                    if (chosenTts.sampleRate != outRate) {
                                        spoken = AudioPostProcessor.resample(spoken, chosenTts.sampleRate, outRate)
                                    }
                                    if (spoken.isNotEmpty()) rendered += spoken
                                    if (sentenceIndex < sentences.lastIndex && gapFrames > 0) rendered += FloatArray(gapFrames)
                                }
                                narration = concatenate(rendered)
                                onLog("[tts] line ${index + 1}: ${narration.size * 1000L / outRate} ms audio, ${sentences.size} sentences")
                                lineStatus = "spoken"
                                lastError = null
                                mostRecentError = null
                                break
                            } catch (e: CancellationException) {
                                throw e
                            } catch (e: Exception) {
                                lastError = e.message ?: e.javaClass.simpleName
                                mostRecentError = lastError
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
                    wav.checkpoint()
                    onCheckpoint(index + 1, totalChunks, attemptsTotal, lastError ?: mostRecentError)
                    val percent = 60 + (39.0 * (index + 1) / totalChunks).toInt().coerceIn(0, 39)
                    onProgress("3.${index + 1} line ${index + 1}/$totalChunks", percent)
                }
            }

            wav.padTo(totalOutputFrames)
            wav.checkpoint()
            onProgress("9.9 Done", 100)
            completed = true
            return@withContext output
        } finally {
            runCatching { translator.close() }
            if (translator !== mlKit) runCatching { mlKit.close() }
            runCatching { femaleTts.close() }
            if (femaleTts !== maleTts) runCatching { maleTts.close() }
            runCatching { asr.close() }
            runCatching { writer?.close() }
            if (completed) {
                pcmFile.delete()
                pcmMarker.delete()
            }
        }
    }

    private suspend fun prepareWithHeartbeat(label: String, block: suspend () -> Unit) = coroutineScope {
        val heartbeat = launch {
            var seconds = 0
            while (true) {
                delay(10_000)
                seconds += 10
                onLog("[heartbeat] $label is still waiting (${seconds}s)")
            }
        }
        try {
            block()
        } finally {
            heartbeat.cancel()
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
