package app.dubstudio

/** Durable state for the single resumable dubbing job. */
data class JobRecord(
    val sourcePath: String,
    val voiceId: String,
    val sourceLang: String,
    val outputPath: String,
    val pcmPath: String,
    val femaleVoiceId: String = "",
    val musicMixPercent: Int = 18,
    val chunksDone: Int = 0,
    val totalChunks: Int = 0,
    val attempts: Int = 0,
    val status: String = STATUS_RUNNING,
    val lastError: String? = null,
) {
    val isResumable: Boolean get() = status == STATUS_RUNNING || status == STATUS_PAUSED || status == STATUS_FAILED

    companion object {
        const val STATUS_RUNNING = "running"
        const val STATUS_PAUSED = "paused"
        const val STATUS_FAILED = "failed"
        const val STATUS_COMPLETE = "complete"
    }
}
