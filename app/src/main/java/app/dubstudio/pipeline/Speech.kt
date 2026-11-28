package app.dubstudio.pipeline

/** Speech to text, running on the phone. */
interface SpeechToText {
    suspend fun transcribe(samples: FloatArray): String
    fun close()
}

/** Text to speech, running on the phone. */
interface TextToSpeech {
    val sampleRate: Int
    suspend fun speak(text: String): FloatArray
    fun close()
}
