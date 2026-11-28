package app.dubstudio.pipeline

/** Anything that can turn one line of text into another language. */
interface Translator {
    suspend fun prepare()
    suspend fun translate(text: String): String
    fun close()
}

/** Code -> English name, used in the prompt we send to a text model. */
val LANGUAGE_NAMES = mapOf(
    "en" to "English",
    "hi" to "Hindi",
    "ta" to "Tamil",
    "te" to "Telugu",
    "bn" to "Bengali",
    "gu" to "Gujarati",
    "mr" to "Marathi",
    "kn" to "Kannada",
    "ml" to "Malayalam",
    "pa" to "Punjabi",
    "ur" to "Urdu",
)
