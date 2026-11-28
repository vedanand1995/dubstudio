package app.dubstudio

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import java.io.File

/** Recovery starts only from a visible Activity; background boot start is platform-restricted. */
object AutoResume {
    fun resumeFromVisibleApp(context: Context) {
        val record = JobStore(context).load() ?: return
        if (record.status != JobRecord.STATUS_RUNNING || DubEngine.state.value.running) return
        if (!File(record.sourcePath).isFile) {
            JobStore(context).save(record.copy(status = JobRecord.STATUS_FAILED, lastError = "Original input file is missing"))
            return
        }
        runCatching { DubService.resume(context.applicationContext) }
            .onFailure { DubLog(context).append("[resume-error] ${it.message}") }
    }

    fun notifyIncompleteJob(context: Context) {
        val record = JobStore(context).load() ?: return
        if (!record.isResumable) return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.getSystemService(NotificationManager::class.java)
                .createNotificationChannel(NotificationChannel(BOOT_CHANNEL, "DubStudio recovery", NotificationManager.IMPORTANCE_DEFAULT))
        }
        val open = PendingIntent.getActivity(
            context, 410, Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        val error = record.lastError?.let { "\n$it" }.orEmpty()
        val notification = NotificationCompat.Builder(context, BOOT_CHANNEL)
            .setSmallIcon(android.R.drawable.stat_sys_upload_done)
            .setContentTitle("DubStudio: adhoora job mila")
            .setContentText("${record.chunksDone}/${record.totalChunks} lines ho chuki hain. App kholkar resume karein.$error")
            .setStyle(NotificationCompat.BigTextStyle().bigText("${record.chunksDone}/${record.totalChunks} lines ho chuki hain. Android restart ke baad background me dataSync service shuru nahi kar sakti; app kholkar resume karein.$error"))
            .setContentIntent(open)
            .setAutoCancel(true)
            .build()
        runCatching { NotificationManagerCompat.from(context).notify(BOOT_NOTIFICATION_ID, notification) }
    }

    private const val BOOT_CHANNEL = "dubstudio-recovery"
    private const val BOOT_NOTIFICATION_ID = 87
}

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            DubLog(context).append("[boot] reboot detected; showing resume notification (dataSync cannot start from BOOT_COMPLETED on target 35)")
            AutoResume.notifyIncompleteJob(context)
        }
    }
}

class DubApp : android.app.Application() {
    override fun onCreate() {
        super.onCreate()
        val record = JobStore(this).load()
        if (record?.status == JobRecord.STATUS_RUNNING) {
            DubLog(this).append("[resume] incomplete job available; it will resume when the app is visible")
        }
    }
}
