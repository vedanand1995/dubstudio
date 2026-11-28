package app.dubstudio

import android.content.Context
import android.util.AtomicFile
import org.json.JSONObject
import java.io.File

/** Writes job.json atomically so process death cannot leave a half-written checkpoint. */
class JobStore(context: Context) {
    private val atomic = AtomicFile(File(context.filesDir, "job.json"))

    @Synchronized
    fun load(): JobRecord? = runCatching {
        if (!atomic.baseFile.exists()) return null
        val json = JSONObject(atomic.openRead().bufferedReader().use { it.readText() })
        JobRecord(
            sourcePath = json.getString("sourcePath"),
            voiceId = json.getString("voiceId"),
            sourceLang = json.optString("sourceLang", "en"),
            outputPath = json.getString("outputPath"),
            pcmPath = json.optString("pcmPath", ""),
            femaleVoiceId = json.optString("femaleVoiceId", ""),
            musicMixPercent = json.optInt("musicMixPercent", 18).coerceIn(0, 50),
            chunksDone = json.optInt("chunksDone", 0).coerceAtLeast(0),
            totalChunks = json.optInt("totalChunks", 0).coerceAtLeast(0),
            attempts = json.optInt("attempts", 0).coerceAtLeast(0),
            status = json.optString("status", JobRecord.STATUS_RUNNING),
            lastError = json.optString("lastError").takeIf { it.isNotBlank() },
        )
    }.getOrNull()

    @Synchronized
    fun save(record: JobRecord) {
        val json = JSONObject()
            .put("sourcePath", record.sourcePath)
            .put("voiceId", record.voiceId)
            .put("femaleVoiceId", record.femaleVoiceId)
            .put("sourceLang", record.sourceLang)
            .put("outputPath", record.outputPath)
            .put("pcmPath", record.pcmPath)
            .put("musicMixPercent", record.musicMixPercent)
            .put("chunksDone", record.chunksDone)
            .put("totalChunks", record.totalChunks)
            .put("attempts", record.attempts)
            .put("status", record.status)
            .put("lastError", record.lastError ?: "")
        var stream: java.io.FileOutputStream? = null
        try {
            stream = atomic.startWrite()
            stream.write(json.toString().toByteArray(Charsets.UTF_8))
            stream.fd.sync()
            atomic.finishWrite(stream)
        } catch (error: Throwable) {
            stream?.let { atomic.failWrite(it) }
            throw error
        }
    }

    @Synchronized
    fun clear() {
        atomic.delete()
    }
}
