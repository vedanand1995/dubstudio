package app.dubstudio

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import app.dubstudio.pipeline.DubPipeline
import app.dubstudio.pipeline.ModelStore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import java.io.File

/**
 * Runs the dub in a foreground service so the phone does not stop it when the
 * screen goes off or the user leaves the app.
 */
class DubService : Service() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var job: Job? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_CANCEL -> {
                job?.cancel()
                DubEngine.update {
                    it.copy(running = false, stage = "Rok diya", error = "Aapne rok diya")
                }
                stopSelf()
                return START_NOT_STICKY
            }
            ACTION_START -> {
                val sourcePath = intent.getStringExtra(EXTRA_SOURCE)
                val voiceId = intent.getStringExtra(EXTRA_VOICE).orEmpty()
                val lang = intent.getStringExtra(EXTRA_LANG) ?: "en"
                val mixPercent = intent.getIntExtra(EXTRA_MIX_PERCENT, 18).coerceIn(0, 50)
                if (sourcePath == null || voiceId.isEmpty()) {
                    stopSelf()
                    return START_NOT_STICKY
                }
                startForegroundSafe(0)
                start(sourcePath, voiceId, lang, mixPercent)
            }
        }
        return START_NOT_STICKY
    }

    private fun start(sourcePath: String, voiceId: String, lang: String, mixPercent: Int) {
        job?.cancel()
        DubEngine.reset()
        val log = DubLog(this)
        log.append("[job] start source=$sourcePath lang=$lang mix=$mixPercent%")
        DubEngine.update {
            it.copy(running = true, stage = "Shuru", percent = 0, lastLog = log.lastLine())
        }

        job = scope.launch {
            try {
                val store = ModelStore(this@DubService)
                val voice = store.manifest().voices.firstOrNull { it.id == voiceId }
                    ?: throw IllegalStateException("Voice model nahi mila")

                val outDir = File(filesDir, "dubs").apply { mkdirs() }
                val output = File(outDir, "dub-${System.currentTimeMillis()}.wav")

                val pipeline = DubPipeline(
                    context = this@DubService,
                    source = File(sourcePath),
                    voice = voice,
                    sourceLang = lang,
                    output = output,
                    onProgress = { stage, percent ->
                        log.append("[$stage] $percent%")
                        DubEngine.update { it.copy(stage = stage, percent = percent, lastLog = log.lastLine()) }
                        updateNotification(stage, percent)
                    },
                    musicMixPercent = mixPercent,
                    onLog = { message ->
                        log.append(message)
                        DubEngine.update { it.copy(lastLog = log.lastLine()) }
                    },
                )

                pipeline.run()

                DubEngine.update {
                    it.copy(
                        running = false,
                        stage = "Dub taiyaar",
                        percent = 100,
                        outputPath = output.absolutePath,
                        lastLog = log.lastLine(),
                    )
                }
                log.append("[job] completed output=${output.name}")
                notifyDone(output)
            } catch (e: CancellationException) {
                log.append("[job] cancelled")
                DubEngine.update { it.copy(running = false, stage = "Rok diya", error = null, lastLog = log.lastLine()) }
            } catch (e: Throwable) {
                val message = e.message ?: e::class.java.simpleName
                log.append("[job-error] $message")
                DubEngine.update { it.copy(running = false, stage = "Fail", error = message, lastLog = log.lastLine()) }
            } finally {
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
        }
    }

    private fun startForegroundSafe(percent: Int) {
        val notification = buildNotification("Dub shuru ho raha hai", percent)
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                startForeground(
                    NOTIFICATION_ID,
                    notification,
                    android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC,
                )
            } else {
                startForeground(NOTIFICATION_ID, notification)
            }
        } catch (_: Exception) {
            // Android 12+ can refuse a foreground start when the app is in the
            // background; the job still runs while the process lives.
        }
    }

    private fun updateNotification(stage: String, percent: Int) {
        runCatching {
            NotificationManagerCompat.from(this).notify(
                NOTIFICATION_ID,
                buildNotification(stage, percent),
            )
        }
    }

    private fun notifyDone(file: File) {
        runCatching {
            NotificationManagerCompat.from(this).notify(
                NOTIFICATION_ID + 1,
                buildNotification("Dub taiyaar: ${file.name}", 100),
            )
        }
    }

    private fun buildNotification(stage: String, percent: Int): android.app.Notification {
        val manager = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel(CHANNEL, "Dubbing", NotificationManager.IMPORTANCE_LOW)
            )
        }
        val open = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        val cancel = PendingIntent.getService(
            this,
            1,
            Intent(this, DubService::class.java).setAction(ACTION_CANCEL),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        return NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(android.R.drawable.stat_sys_upload)
            .setContentTitle("DubStudio")
            .setContentText(stage)
            .setContentIntent(open)
            .setOngoing(percent < 100)
            .setOnlyAlertOnce(true)
            .setProgress(100, percent, false)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Cancel", cancel)
            .build()
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    companion object {
        const val ACTION_START = "app.dubstudio.START"
        const val ACTION_CANCEL = "app.dubstudio.CANCEL"
        const val EXTRA_SOURCE = "source"
        const val EXTRA_VOICE = "voice"
        const val EXTRA_LANG = "lang"
        const val EXTRA_MIX_PERCENT = "mix_percent"
        private const val CHANNEL = "dubbing"
        private const val NOTIFICATION_ID = 42

        fun start(context: Context, source: File, voiceId: String, lang: String, mixPercent: Int = 18) {
            val intent = Intent(context, DubService::class.java).apply {
                action = ACTION_START
                putExtra(EXTRA_SOURCE, source.absolutePath)
                putExtra(EXTRA_VOICE, voiceId)
                putExtra(EXTRA_LANG, lang)
                putExtra(EXTRA_MIX_PERCENT, mixPercent.coerceIn(0, 50))
            }
            androidx.core.content.ContextCompat.startForegroundService(context, intent)
        }
    }
}
