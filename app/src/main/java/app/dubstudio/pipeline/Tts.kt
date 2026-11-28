package app.dubstudio.pipeline

import com.k2fsa.sherpa.onnx.OfflineTts
import com.k2fsa.sherpa.onnx.OfflineTtsConfig
import com.k2fsa.sherpa.onnx.OfflineTtsModelConfig
import com.k2fsa.sherpa.onnx.OfflineTtsVitsModelConfig

/** Piper/VITS voice running on the phone through sherpa-onnx. */
class PiperTts(
    files: TtsFiles,
    threads: Int = 2,
    private val speed: Float = 1.0f,
) : TextToSpeech {
    private val tts: OfflineTts
    override val sampleRate: Int

    init {
        val config = OfflineTtsConfig(
            model = OfflineTtsModelConfig(
                vits = OfflineTtsVitsModelConfig(
                    model = files.model.absolutePath,
                    tokens = files.tokens.absolutePath,
                    dataDir = files.dataDir?.absolutePath ?: "",
                    lengthScale = 1.0f,
                ),
                numThreads = threads,
                provider = "cpu",
                debug = false,
            ),
            maxNumSentences = 1,
        )
        tts = OfflineTts(config = config)
        sampleRate = tts.sampleRate()
    }

    override suspend fun speak(text: String): FloatArray =
        tts.generate(text = text, sid = 0, speed = speed).samples

    override fun close() = tts.release()
}
