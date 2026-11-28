package app.dubstudio

import android.util.AtomicFile
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/** Durable ASR transcript sidecar; SRT content is never used to modify these recognized lines. */
class TranscriptStore(file: File) {
    private val atomic = AtomicFile(file)

    @Synchronized
    fun upsert(segment: TranscriptSegment) {
        val segments = load().associateBy { it.chunkIndex }.toMutableMap()
        segments[segment.chunkIndex] = segment
        save(segments.values.sortedBy { it.chunkIndex })
    }

    @Synchronized
    fun load(): List<TranscriptSegment> = runCatching {
        if (!atomic.baseFile.exists()) return emptyList()
        val array = JSONArray(atomic.openRead().bufferedReader().use { it.readText() })
        (0 until array.length()).map { i ->
            val obj = array.getJSONObject(i)
            TranscriptSegment(
                chunkIndex = obj.getInt("chunkIndex"),
                startMs = obj.getLong("startMs"),
                endMs = obj.getLong("endMs"),
                text = obj.getString("text"),
            )
        }
    }.getOrDefault(emptyList())

    @Synchronized
    private fun save(segments: List<TranscriptSegment>) {
        val array = JSONArray()
        segments.forEach { segment ->
            array.put(JSONObject()
                .put("chunkIndex", segment.chunkIndex)
                .put("startMs", segment.startMs)
                .put("endMs", segment.endMs)
                .put("text", segment.text))
        }
        var stream: java.io.FileOutputStream? = null
        try {
            stream = atomic.startWrite()
            stream.write(array.toString().toByteArray(Charsets.UTF_8))
            stream.fd.sync()
            atomic.finishWrite(stream)
        } catch (error: Throwable) {
            stream?.let { atomic.failWrite(it) }
            throw error
        }
    }
}

data class TranscriptSegment(val chunkIndex: Int, val startMs: Long, val endMs: Long, val text: String)
