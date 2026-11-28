package app.dubstudio.pipeline

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale

/** Fully on-device OPUS-MT fallback. Pass an app-private directory owned by the caller. */
class OfflineTranslator(
    private val modelDirectory: File,
    sourceCode: String,
    targetCode: String = "hi",
) : Translator {
    private val source = sourceCode.lowercase(Locale.ROOT).substringBefore('-')
    private val target = targetCode.lowercase(Locale.ROOT).substringBefore('-')
    private var direct: OpusMt? = null
    private var sourceToEnglish: OpusMt? = null

    override suspend fun prepare() = withContext(Dispatchers.IO) {
        require(modelDirectory.isAbsolute) { "Model directory must be an absolute app-private path" }
        require(target == "hi") { "OPUS-MT fallback currently supports Hindi target only (requested '$target')" }
        require(source == "en" || source in SOUTH_INDIAN_CODES) {
            "OPUS-MT fallback supports English or listed South Indian source languages; unsupported '$source'"
        }
        modelDirectory.mkdirs()
        if (source == "en") {
            direct = OpusMt(File(modelDirectory, "en-hi"), "Xenova/opus-mt-en-hi").also { it.prepare() }
        } else {
            sourceToEnglish = OpusMt(File(modelDirectory, "mul-en"), "Xenova/opus-mt-mul-en").also { it.prepare() }
            direct = OpusMt(File(modelDirectory, "en-hi"), "Xenova/opus-mt-en-hi").also { it.prepare() }
        }
    }

    override suspend fun translate(text: String): String {
        if (text.isBlank()) return ""
        val directModel = direct ?: error("OfflineTranslator.prepare() must complete before translate()")
        val intermediate = if (source == "en") text else {
            (sourceToEnglish ?: error("Source-to-English model has not been prepared")).translate(text)
        }
        if (intermediate.isBlank()) return ""
        return directModel.translate(intermediate)
    }

    override fun close() {
        direct?.close()
        sourceToEnglish?.close()
        direct = null
        sourceToEnglish = null
    }

    companion object {
        private val SOUTH_INDIAN_CODES = setOf("ta", "te", "kn", "ml", "tcy", "gom", "mai", "mni", "brx", "sat")
    }
}
