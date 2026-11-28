package app.dubstudio

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** App-private, append-only operational log for long-running dubbing jobs. */
class DubLog(context: Context) {
    val file: File = File(context.filesDir, "dubstudio.log")
    private val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US)

    @Synchronized
    fun append(message: String) {
        runCatching {
            file.parentFile?.mkdirs()
            file.appendText("[${formatter.format(Date())}] $message\n", Charsets.UTF_8)
            if (file.length() > MAX_BYTES) {
                val recent = file.readText(Charsets.UTF_8).takeLast(KEEP_BYTES)
                file.writeText(recent.substringAfter('\n', recent), Charsets.UTF_8)
            }
        }
    }

    @Synchronized
    fun lastLine(): String? = runCatching {
        if (!file.isFile) null else file.useLines { it.lastOrNull() }
    }.getOrNull()

    @Synchronized
    fun readAll(): String = runCatching {
        if (file.isFile) file.readText(Charsets.UTF_8) else ""
    }.getOrDefault("")

    private companion object {
        const val MAX_BYTES = 2 * 1024 * 1024L
        const val KEEP_BYTES = 1024 * 1024
    }
}
