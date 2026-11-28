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
import androidx.core.content.ContextCompat
import app.dubstudio.pipeline.DubPipeline
import app.dubstudio.pipeline.ModelStore
import app.dubstudio.pipeline.Mp4Muxer
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** Foreground service owns all dubbing work; UI lifecycle never owns the job. */
class DubService : Service() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var job: Job? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_CANCEL -> {
                JobStore(this).load()?.let { JobStore(this).save(it.copy(status = JobRecord.STATUS_PAUSED)) }
                job?.cancel()
                stopSelf()
                return START_NOT_STICKY
            }
            ACTION_RESUME -> {
                val record = JobStore(this).load()
                if (record == null || !record.isResumable) {
                    DubEngine.update { it.copy(running = false, stage = "Resume ke liye job nahi mila") }
                    stopSelf()
                    return START_NOT_STICKY
                }
                if (!File(record.sourcePath).isFile) {
                    val message = "Original source file not found: ${record.sourcePath}"
                    JobStore(this).save(record.copy(status = JobRecord.STATUS_FAILED, lastError = message))
                    DubEngine.update { it.copy(running = false, stage = "Resume fail", error = message) }
                    stopSelf()
                    return START_NOT_STICKY
                }
                startForegroundSafe(record.chunksDone)
                startJob(record)
            }
            ACTION_START -> {
                val sourcePath = intent.getStringExtra(EXTRA_SOURCE)
                val voiceId = intent.getStringExtra(EXTRA_VOICE).orEmpty()
                val femaleVoiceId = intent.getStringExtra(EXTRA_FEMALE_VOICE).orEmpty()
                val lang = intent.getStringExtra(EXTRA_LANG) ?: "en"
                val mixPercent = intent.getIntExtra(EXTRA_MIX_PERCENT, 18).coerceIn(0, 50)
                if (sourcePath == null || voiceId.isEmpty() || !File(sourcePath).isFile) {
                    stopSelf()
                    return START_NOT_STICKY
                }
                startForegroundSafe(0)
                val record = try {
                    createPersistentRecord(sourcePath, voiceId, femaleVoiceId, lang, mixPercent)
                } catch (error: Throwable) {
                    DubEngine.update { it.copy(running = false, stage = "File copy fail", error = error.message) }
                    stopForeground(STOP_FOREGROUND_REMOVE)
                    stopSelf()
                    return START_NOT_STICKY
                }
                JobStore(this).save(record)
                startJob(record)
            }
        }
        return START_NOT_STICKY
    }

    private fun createPersistentRecord(
        sourcePath: String,
        voiceId: String,
        femaleVoiceId: String,
        lang: String,
        mixPercent: Int,
    ): JobRecord {
        val incoming = File(sourcePath)
        val jobDir = File(filesDir, "dubstudio-jobs/job-${System.currentTimeMillis()}").apply { mkdirs() }
        val durableInputs = File(filesDir, "dubstudio-inputs").canonicalPath + File.separator
        val source = if (incoming.canonicalPath.startsWith(durableInputs)) {
            incoming
        } else {
            File(jobDir, "source.${incoming.extension.ifBlank { "bin" }}").also { incoming.copyTo(it, overwrite = true) }
        }
        val wav = File(jobDir, "dub.wav")
        val pcm = File(jobDir, "source-16khz-mono.pcm")
        DubLog(this).append("[job] durable input copied (${source.length() / 1024 / 1024} MB)")
        return JobRecord(
            sourcePath = source.absolutePath,
            voiceId = voiceId,
            femaleVoiceId = femaleVoiceId,
            sourceLang = lang,
            outputPath = wav.absolutePath,
            pcmPath = pcm.absolutePath,
            musicMixPercent = mixPercent,
            status = JobRecord.STATUS_RUNNING,
        )
    }

    private fun startJob(initialRecord: JobRecord) {
        job?.cancel()
        val jobStore = JobStore(this)
        var record = initialRecord.copy(status = JobRecord.STATUS_RUNNING, lastError = null)
        jobStore.save(record)
        DubEngine.reset()
        DubEngine.update {
            it.copy(
                running = true,
                stage = if (record.chunksDone > 0) "Resume ${record.chunksDone}/${record.totalChunks}" else "Shuru",
                percent = if (record.totalChunks > 0) (record.chunksDone * 100 / record.totalChunks) else 0,
                lastLog = DubLog(this).lastLine(),
            )
        }
        val log = DubLog(this)
        log.append("[job] start source=${record.sourcePath} lang=${record.sourceLang} chunks=${record.chunksDone}/${record.totalChunks}")

        job = scope.launch {
            try {
                val modelStore = ModelStore(this@DubService)
                val manifest = modelStore.manifest()
                val maleVoice = manifest.voices.firstOrNull { it.id == record.voiceId }
                    ?: throw IllegalStateException("Selected male voice model was not found")
                val femaleVoice = manifest.voices.firstOrNull { it.id == record.femaleVoiceId } ?: maleVoice
                val output = File(record.outputPath)
                val pcm = File(record.pcmPath)
                val transcript = TranscriptStore(File(output.parentFile, "transcript.json"))
                val pipeline = DubPipeline(
                    context = this@DubService,
                    source = File(record.sourcePath),
                    voice = maleVoice,
                    femaleVoice = femaleVoice,
                    sourceLang = record.sourceLang,
                    output = output,
                    onProgress = { stage, percent ->
                        log.append("[$stage] $percent%")
                        DubEngine.update { it.copy(stage = stage, percent = percent, lastLog = log.lastLine()) }
                        updateNotification(stage, percent)
                    },
                    musicMixPercent = record.musicMixPercent,
                    onLog = { message ->
                        log.append(message)
                        DubEngine.update { it.copy(lastLog = log.lastLine()) }
                    },
                    pcmFile = pcm,
                    startChunk = record.chunksDone,
                    onCheckpoint = { done, total, attempts, error ->
                        record = record.copy(
                            chunksDone = done,
                            totalChunks = total,
                            attempts = attempts,
                            status = JobRecord.STATUS_RUNNING,
                            lastError = error,
                        )
                        jobStore.save(record)
                    },
                    onTranscript = { index, startMs, endMs, text ->
                        transcript.upsert(TranscriptSegment(index, startMs, endMs, text))
                    },
                )
                val wav = pipeline.run()
                var finalOutput = wav
                val source = File(record.sourcePath)
                if (source.extension.lowercase() in VIDEO_EXTENSIONS) {
                    val mp4 = File(wav.parentFile, "dubbed-${wav.nameWithoutExtension}.mp4")
                    try {
                        withContext(Dispatchers.IO) { Mp4Muxer.mux(source, wav, mp4) }
                        finalOutput = mp4
                        log.append("[mux] MP4 created with original video and dubbed AAC audio")
                    } catch (error: Throwable) {
                        mp4.delete()
                        log.append("[mux-failed] Keeping WAV fallback: ${error.message ?: error.javaClass.simpleName}")
                    }
                }
                record = record.copy(
                    outputPath = finalOutput.absolutePath,
                    status = JobRecord.STATUS_COMPLETE,
                    lastError = null,
                )
                jobStore.save(record)
                DubEngine.update {
                    it.copy(running = false, stage = "Dub taiyaar", percent = 100,
                        outputPath = finalOutput.absolutePath, error = null, lastLog = log.lastLine())
                }
                log.append("[job] completed output=${finalOutput.name}")
                notifyDone(finalOutput)
            } catch (e: CancellationException) {
                record = record.copy(status = JobRecord.STATUS_PAUSED, lastError = null)
                jobStore.save(record)
                log.append("[job] paused at ${record.chunksDone}/${record.totalChunks}; checkpoint retained")
                DubEngine.update { it.copy(running = false, stage = "Rok diya", error = null, lastLog = log.lastLine()) }
            } catch (e: Throwable) {
                val message = e.message ?: e::class.java.simpleName
                record = record.copy(status = JobRecord.STATUS_FAILED, lastError = message)
                jobStore.save(record)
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
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(NOTIFICATION_ID, notification, android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }
    }

    override fun onTimeout(startId: Int, fgsType: Int) {
        job?.cancel()
        JobStore(this).load()?.let { JobStore(this).save(it.copy(status = JobRecord.STATUS_PAUSED, lastError = "Android foreground-service time limit reached")) }
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf(startId)
    }

    private fun updateNotification(stage: String, percent: Int) {
        runCatching { NotificationManagerCompat.from(this).notify(NOTIFICATION_ID, buildNotification(stage, percent)) }
    }

    private fun notifyDone(file: File) {
        runCatching { NotificationManagerCompat.from(this).notify(NOTIFICATION_ID + 1, buildNotification("Dub taiyaar: ${file.name}", 100)) }
    }

    private fun buildNotification(stage: String, percent: Int): android.app.Notification {
        val manager = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(NotificationChannel(CHANNEL, "Dubbing", NotificationManager.IMPORTANCE_LOW))
        }
        val open = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        val cancel = PendingIntent.getService(this, 1, Intent(this, DubService::class.java).setAction(ACTION_CANCEL), PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        return NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(android.R.drawable.stat_sys_upload)
            .setContentTitle("DubStudio")
            .setContentText(stage)
            .setContentIntent(open)
            .setOngoing(percent < 100)
            .setOnlyAlertOnce(true)
            .setProgress(100, percent, false)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Pause", cancel)
            .build()
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    companion object {
        const val ACTION_START = "app.dubstudio.START"
        const val ACTION_CANCEL = "app.dubstudio.CANCEL"
        const val ACTION_RESUME = "app.dubstudio.RESUME"
        const val EXTRA_SOURCE = "source"
        const val EXTRA_VOICE = "voice"
        const val EXTRA_FEMALE_VOICE = "female_voice"
        const val EXTRA_LANG = "lang"
        const val EXTRA_MIX_PERCENT = "mix_percent"
        private const val CHANNEL = "dubbing"
        private const val NOTIFICATION_ID = 42
        private val VIDEO_EXTENSIONS = setOf("mp4", "mkv", "webm", "mov", "3gp", "avi")

        fun start(
            context: Context,
            source: File,
            voiceId: String,
            lang: String,
            mixPercent: Int = 18,
            femaleVoiceId: String = voiceId,
        ) {
            val intent = Intent(context, DubService::class.java).apply {
                action = ACTION_START
                putExtra(EXTRA_SOURCE, source.absolutePath)
                putExtra(EXTRA_VOICE, voiceId)
                putExtra(EXTRA_FEMALE_VOICE, femaleVoiceId)
                putExtra(EXTRA_LANG, lang)
                putExtra(EXTRA_MIX_PERCENT, mixPercent.coerceIn(0, 50))
            }
            ContextCompat.startForegroundService(context, intent)
        }

        fun resume(context: Context) {
            ContextCompat.startForegroundService(context, Intent(context, DubService::class.java).setAction(ACTION_RESUME))
        }
    }
}
