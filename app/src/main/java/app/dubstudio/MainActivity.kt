package app.dubstudio

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.media.MediaMetadataRetriever
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.dubstudio.pipeline.MlKitTranslator
import app.dubstudio.pipeline.ModelStore
import app.dubstudio.pipeline.OfflineTranslator
import app.dubstudio.pipeline.SrtVerifier
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale
import kotlin.math.floor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) { DubScreen() }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Starting from a visible Activity is allowed; BOOT_COMPLETED itself only posts a notice.
        Handler(Looper.getMainLooper()).post { AutoResume.resumeFromVisibleApp(this) }
    }
}

private val SOURCE_LANGUAGES = listOf(
    "en" to "English", "hi" to "Hindi", "ta" to "Tamil", "te" to "Telugu",
    "bn" to "Bengali", "gu" to "Gujarati", "mr" to "Marathi", "kn" to "Kannada",
    "ml" to "Malayalam", "pa" to "Punjabi", "ur" to "Urdu",
)

@Composable
private fun DubScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val state by DubEngine.state.collectAsStateWithLifecycle()
    val store = remember { ModelStore(context) }
    val voices = remember { runCatching { store.manifest().voices }.getOrDefault(emptyList()) }
    val maleVoices = remember(voices) { voices.filter { it.label.contains("male", true) && !it.label.contains("female", true) } }
    val femaleVoices = remember(voices) { voices.filter { it.label.contains("female", true) } }
    val defaultMale = maleVoices.firstOrNull()
    val defaultFemale = femaleVoices.firstOrNull { it.code == defaultMale?.code } ?: femaleVoices.firstOrNull()
    var maleVoiceId by remember { mutableStateOf(defaultMale?.id.orEmpty()) }
    var femaleVoiceId by remember { mutableStateOf(defaultFemale?.id.orEmpty()) }
    var sourceLang by remember { mutableStateOf("en") }
    var picked by remember { mutableStateOf<File?>(null) }
    var preparing by remember { mutableStateOf(false) }
    var musicMix by remember { mutableStateOf(18f) }
    var showLog by remember { mutableStateOf(false) }
    var downloadingModels by remember { mutableStateOf(false) }
    var modelStatus by remember { mutableStateOf("") }
    var pendingOutput by remember { mutableStateOf<File?>(null) }
    var currentJob by remember { mutableStateOf(JobStore(context).load()) }
    var srtResult by remember { mutableStateOf<String?>(null) }
    var srtBusy by remember { mutableStateOf(false) }
    var previewBitmap by remember { mutableStateOf<Bitmap?>(null) }
    val selectedMale = voices.firstOrNull { it.id == maleVoiceId } ?: defaultMale
    val selectedFemale = voices.firstOrNull { it.id == femaleVoiceId } ?: defaultFemale
    val targetCode = selectedMale?.code.orEmpty()
    val pairFemale = selectedFemale?.takeIf { it.code == targetCode } ?: selectedMale
    val prefs = remember { context.getSharedPreferences("model-status", Context.MODE_PRIVATE) }
    val modelPairInstalled = remember(sourceLang, targetCode, state.percent, downloadingModels) {
        prefs.getBoolean("translation_${sourceLang}_$targetCode", false)
    }

    LaunchedEffect(Unit) {
        val lastLine = withContext(Dispatchers.IO) { DubLog(context).lastLine() }
        if (lastLine != null) DubEngine.update { it.copy(lastLog = lastLine) }
        currentJob = withContext(Dispatchers.IO) { JobStore(context).load() }
    }
    LaunchedEffect(state.running, state.percent, state.error) {
        currentJob = withContext(Dispatchers.IO) { JobStore(context).load() }
    }
    LaunchedEffect(currentJob?.sourcePath) {
        previewBitmap = withContext(Dispatchers.IO) {
            val path = currentJob?.sourcePath ?: return@withContext null
            runCatching {
                MediaMetadataRetriever().use { retriever ->
                    retriever.setDataSource(path)
                    retriever.getFrameAtTime(0L, MediaMetadataRetriever.OPTION_CLOSEST_SYNC)
                }
            }.getOrNull()
        }
    }

    val saveOutput = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("*/*")) { uri: Uri? ->
        val file = pendingOutput
        pendingOutput = null
        if (uri != null && file != null) scope.launch {
            val error = runCatching {
                withContext(Dispatchers.IO) {
                    context.contentResolver.openOutputStream(uri)?.use { out -> file.inputStream().use { it.copyTo(out) } }
                        ?: throw IllegalStateException("Could not open selected destination")
                }
            }.exceptionOrNull()
            Toast.makeText(context, if (error == null) "Saved" else "Save failed: ${error.message}", Toast.LENGTH_LONG).show()
        }
    }
    val notificationPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            preparing = true
            try { picked = copyToCache(context, uri) }
            catch (e: Throwable) { Toast.makeText(context, "File copy failed: ${e.message}", Toast.LENGTH_LONG).show() }
            finally { preparing = false }
        }
    }
    val srtPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            srtBusy = true
            try {
                val content = withContext(Dispatchers.IO) {
                    context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
                        ?: throw IllegalStateException("Could not read SRT")
                }
                val record = JobStore(context).load() ?: throw IllegalStateException("No dubbing transcript is available yet")
                val transcript = TranscriptStore(File(File(record.outputPath).parentFile, "transcript.json")).load().associateBy { it.chunkIndex }
                val parsed = SrtVerifier.parse(content)
                if (parsed.cues.isEmpty()) throw IllegalArgumentException(parsed.errors.firstOrNull()?.message ?: "SRT contains no valid cues")
                val results = parsed.cues.map { cue ->
                    val chunk = floor(cue.startMs.toDouble() / SrtVerifier.ASR_WINDOW_DURATION_MS).toInt()
                    val start = chunk * SrtVerifier.ASR_WINDOW_DURATION_MS
                    val recognized = transcript[chunk]?.text?.takeIf { it.isNotBlank() }
                    val verification = recognized?.let {
                        SrtVerifier.verifyCue(cue, it, start, start + SrtVerifier.ASR_WINDOW_DURATION_MS,
                            timingThresholdMs = 750L, minimumTextSimilarity = 0.25)
                    }
                    Triple(cue, chunk, verification)
                }
                val checked = results.mapNotNull { it.third }
                val unavailable = results.filter { it.third == null }
                val mismatches = checked.filter { !it.textMatches || !it.timingMatches }
                srtResult = buildString {
                    append("SRT verification only — transcript was not changed. ")
                    append("${checked.size}/${results.size} cues checked; ${unavailable.size} could not be checked because ASR text is unavailable. ")
                    if (checked.isEmpty()) append("No cue could be compared yet. ")
                    else append("${checked.size - mismatches.size}/${checked.size} checked cues match. ")
                    append("Timing is coarse because ASR currently provides 12-second windows, not word timestamps.\n\n")
                    mismatches.take(80).forEach { r ->
                        append("Cue ${r.cueIndex}: ")
                        if (!r.textMatches) append("text mismatch (${(r.textSimilarity * 100).toInt()}% similarity); ")
                        if (!r.timingMatches) append("outside 12s ASR window (start ${r.startOffsetMs} ms, end ${r.endOffsetMs} ms); ")
                        append("\nSRT: ${r.expectedText}\nASR: ${r.recognizedText}\n\n")
                    }
                    unavailable.take(80).forEach { (cue, chunk, _) ->
                        append("Cue ${cue.index}: not verifiable; no ASR text for the 12s window starting ${chunk * SrtVerifier.ASR_WINDOW_DURATION_MS} ms.\n")
                        append("SRT: ${cue.text}\nASR: unavailable\n\n")
                    }
                    if (parsed.errors.isNotEmpty()) append("Parse errors: ${parsed.errors.size}\n")
                }
            } catch (e: Throwable) {
                srtResult = "SRT verification failed: ${e.message}"
            } finally { srtBusy = false }
        }
    }

    fun downloadAllModels() {
        if (downloadingModels || selectedMale == null) return
        downloadingModels = true
        modelStatus = "1.1 Checking speech model…"
        scope.launch {
            try {
                val manifest = store.manifest()
                store.ensure(manifest.asrUrl, manifest.asrDir) { p -> modelStatus = "1.2 Speech model $p%" }
                store.ensure(selectedMale.url, selectedMale.dir) { p -> modelStatus = "1.3 Male voice $p%" }
                if (pairFemale != null && pairFemale.id != selectedMale.id) {
                    store.ensure(pairFemale.url, pairFemale.dir) { p -> modelStatus = "1.3 Female voice $p%" }
                }
                modelStatus = "1.4 Translation model…"
                val translator = MlKitTranslator(context, "en", targetCode)
                try {
                    try { translator.prepare() }
                    catch (e: Throwable) {
                        if (targetCode != "hi") throw e
                        val fallback = OfflineTranslator(File(store.root, "opus-mt"), "en", "hi")
                        fallback.prepare()
                        val selfTest = fallback.translate("hello")
                        fallback.close()
                        check(selfTest.isNotBlank()) { "OPUS-MT self-test returned empty text" }
                        modelStatus = "Translation fallback ready; hello → $selfTest"
                    }
                    if (!modelStatus.startsWith("Translation fallback ready")) {
                        val probe = translator.selfTest()
                        check(probe.isNotBlank()) { "Translate self-test returned empty text" }
                        modelStatus = "Self-test: hello → $probe"
                    }
                    prefs.edit().putBoolean("translation_en_$targetCode", true).apply()
                } finally { translator.close() }
                DubLog(context).append("[models] all selected models ready; $modelStatus")
                Toast.makeText(context, "Models ready. ${modelStatus}", Toast.LENGTH_LONG).show()
            } catch (e: Throwable) {
                modelStatus = "Model download failed: ${e.message}"
                DubLog(context).append("[models-error] ${e.message}")
                Toast.makeText(context, modelStatus, Toast.LENGTH_LONG).show()
            } finally { downloadingModels = false }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("DubStudio", style = MaterialTheme.typography.headlineMedium)
        if (state.running || preparing || downloadingModels) {
            LinearProgressIndicator(progress = { if (downloadingModels || preparing) 0f else state.percent / 100f }, modifier = Modifier.fillMaxWidth())
        }
        Text("Video ya audio daalo, language chuno — dubbing phone par offline hoti hai.", style = MaterialTheme.typography.bodyMedium)
        state.lastLog?.let { lastLine ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(lastLine, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    TextButton(onClick = { showLog = true }) { Text("Live log") }
                }
            }
        }

        Text("Models", style = MaterialTheme.typography.titleMedium)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("Speech: ${if (store.asrReady(store.manifest())) "installed" else "not installed"}")
                Text("Male voice: ${selectedMale?.let { if (store.voiceReady(it)) "installed" else "not installed" } ?: "not available"}")
                Text("Female voice: ${pairFemale?.let { if (store.voiceReady(it)) "installed" else "not installed" } ?: "not available"}")
                Text("Translation $sourceLang → $targetCode: ${if (modelPairInstalled) "installed" else "not checked / not installed"}")
                Button(onClick = ::downloadAllModels, enabled = !downloadingModels && selectedMale != null, modifier = Modifier.fillMaxWidth()) {
                    if (downloadingModels) CircularProgressIndicator() else Text("Sab model download karo")
                }
                if (modelStatus.isNotBlank()) Text(modelStatus, style = MaterialTheme.typography.bodySmall)
            }
        }

        Text("Source ki bhasha", style = MaterialTheme.typography.titleSmall)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SOURCE_LANGUAGES) { (code, label) -> FilterChip(selected = sourceLang == code, onClick = { sourceLang = code }, label = { Text(label) }) }
        }
        Text("Mahila voice", style = MaterialTheme.typography.titleSmall)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(femaleVoices) { voice ->
                FilterChip(selected = femaleVoiceId == voice.id, onClick = { femaleVoiceId = voice.id }, label = { Text(voice.label) })
            }
        }
        Text("Purush voice", style = MaterialTheme.typography.titleSmall)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(maleVoices) { voice ->
                FilterChip(selected = maleVoiceId == voice.id, onClick = { maleVoiceId = voice.id }, label = { Text(voice.label) })
            }
        }
        Text("Automatic pitch match: 70–350 Hz autocorrelation; threshold 165 Hz. Unknown pitch defaults to mahila voice.", style = MaterialTheme.typography.bodySmall)
        Text("Target language: $targetCode. Select male/female voices of the same language for automatic switching.", style = MaterialTheme.typography.bodySmall)

        Text("Original audio mix: ${musicMix.toInt()}% (vocal removal nahi)", style = MaterialTheme.typography.titleSmall)
        Slider(value = musicMix, onValueChange = { musicMix = it }, valueRange = 0f..50f, steps = 49)
        OutlinedButton(onClick = { picker.launch(arrayOf("video/*", "audio/*")) }, modifier = Modifier.fillMaxWidth()) {
            if (preparing) CircularProgressIndicator() else Text(if (picked == null) "File chuno" else "Doosri file chuno")
        }
        picked?.let { Text("Chuni hui file: ${it.name}", style = MaterialTheme.typography.bodySmall) }
        Button(
            onClick = {
                val file = picked ?: return@Button
                if (Build.VERSION.SDK_INT >= 33) notificationPermission.launch("android.permission.POST_NOTIFICATIONS")
                val male = selectedMale ?: return@Button
                DubService.start(context, file, male.id, sourceLang, musicMix.toInt(), pairFemale?.id ?: male.id)
            },
            enabled = picked != null && selectedMale != null && targetCode.isNotBlank() && !state.running && !preparing && !downloadingModels,
            modifier = Modifier.fillMaxWidth(),
        ) { if (state.running) CircularProgressIndicator() else Text("Dub shuru karo") }

        currentJob?.takeIf { it.isResumable }?.let { record ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text("Adhoora job mila", style = MaterialTheme.typography.titleSmall)
                    Text("${record.chunksDone}/${record.totalChunks} lines ho chuki hain", style = MaterialTheme.typography.bodyMedium)
                    record.lastError?.let { Text("Last error: $it", style = MaterialTheme.typography.bodySmall) }
                    OutlinedButton(
                        onClick = {
                            runCatching { DubService.resume(context) }.onFailure { Toast.makeText(context, it.message, Toast.LENGTH_LONG).show() }
                        },
                        enabled = !state.running,
                    ) { Text("Resume") }
                }
            }
        }

        currentJob?.let { record ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("TV preview / timeline", style = MaterialTheme.typography.titleSmall)
                    previewBitmap?.let { Image(bitmap = it.asImageBitmap(), contentDescription = "Original video preview frame", modifier = Modifier.fillMaxWidth().height(170.dp)) }
                    Text("Lines completed: ${record.chunksDone}/${record.totalChunks} • ${formatTime(record.chunksDone * 12_000L)} / ${formatDuration(context, record.sourcePath)}")
                    LinearProgressIndicator(progress = { if (record.totalChunks == 0) 0f else record.chunksDone.toFloat() / record.totalChunks }, modifier = Modifier.fillMaxWidth())
                    if (state.running && record.chunksDone > 0) {
                        OutlinedButton(onClick = { playPartial(File(record.outputPath), record.chunksDone) }) { Text("Play latest 20–30 sec dub segment") }
                    }
                }
            }
        }

        OutlinedButton(onClick = { srtPicker.launch(arrayOf("application/x-subrip", "text/plain", "*/*")) }, enabled = !srtBusy, modifier = Modifier.fillMaxWidth()) {
            if (srtBusy) CircularProgressIndicator() else Text("Import SRT — verify only")
        }
        srtResult?.let { result ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(result, modifier = Modifier.heightIn(max = 260.dp).verticalScroll(rememberScrollState()), style = MaterialTheme.typography.bodySmall)
                    TextButton(onClick = { srtResult = null }) { Text("Close report") }
                }
            }
        }

        if (state.running || state.percent > 0 || state.error != null) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (state.running) CircularProgressIndicator()
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(state.stage, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                        Text("${state.percent}%", style = MaterialTheme.typography.titleSmall)
                    }
                    LinearProgressIndicator(progress = { state.percent / 100f }, modifier = Modifier.fillMaxWidth())
                    state.error?.let { Text("Error: $it", style = MaterialTheme.typography.bodySmall) }
                    if (state.running) OutlinedButton(onClick = { context.startService(Intent(context, DubService::class.java).setAction(DubService.ACTION_CANCEL)) }) { Text("Pause / Cancel") }
                }
            }
        }

        state.outputPath?.let { path ->
            val file = File(path)
            if (file.exists()) Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(if (file.extension.equals("mp4", true)) "MP4 dub taiyaar" else "Dubbed WAV taiyaar", style = MaterialTheme.typography.titleSmall)
                    Text("${file.name} — ${file.length() / 1024 / 1024} MB", style = MaterialTheme.typography.bodySmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { playFile(context, file) }) { Text("Suno") }
                        OutlinedButton(onClick = { shareFile(context, file) }) { Text("Share") }
                        OutlinedButton(onClick = { pendingOutput = file; saveOutput.launch(file.name) }) { Text("Save as") }
                    }
                    if (file.extension.equals("mp4", true)) {
                        val wav = currentJob?.let { File(File(it.outputPath).parentFile, "dub.wav") }
                        if (wav?.isFile == true) Text("WAV fallback bhi safe hai: ${wav.name}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Pehli baar models download hote hain. Uske baad dubbing aur translation on-device chalti hai; internet sirf missing models ke first download ke liye chahiye.", style = MaterialTheme.typography.bodySmall)
    }

    if (showLog) AlertDialog(
        onDismissRequest = { showLog = false },
        title = { Text("DubStudio live log") },
        text = { Text(DubLog(context).readAll().takeLast(24_000).ifBlank { "Abhi koi log nahi hai." }, modifier = Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState()), style = MaterialTheme.typography.bodySmall) },
        confirmButton = { TextButton(onClick = { showLog = false }) { Text("Close") } },
        dismissButton = {
            Row {
                TextButton(onClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("DubStudio log", DubLog(context).readAll()))
                    Toast.makeText(context, "Log copied", Toast.LENGTH_SHORT).show()
                }) { Text("Copy") }
                TextButton(onClick = { shareLog(context, DubLog(context).readAll()) }) { Text("Share") }
                if (state.running) TextButton(onClick = { context.startService(Intent(context, DubService::class.java).setAction(DubService.ACTION_CANCEL)); showLog = false }) { Text("Cancel") }
            }
        },
    )
}

private suspend fun copyToCache(context: Context, uri: Uri): File = withContext(Dispatchers.IO) {
    val name = context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) cursor.getString(cursor.getColumnIndexOrThrow(OpenableColumns.DISPLAY_NAME)) else null
    } ?: "selected-${System.currentTimeMillis()}"
    val safeName = name.replace(Regex("[^A-Za-z0-9._-]"), "_").takeLast(120)
    val extension = safeName.substringAfterLast('.', "").takeIf { it.isNotBlank() }?.let { ".$it" }
        ?: when (context.contentResolver.getType(uri)?.substringBefore('/')?.lowercase(Locale.ROOT)) { "video" -> ".mp4"; "audio" -> ".wav"; else -> ".bin" }
    val inputDirectory = File(context.filesDir, "dubstudio-inputs").apply { mkdirs() }
    val out = File(inputDirectory, "input-${System.currentTimeMillis()}$extension")
    val input = context.contentResolver.openInputStream(uri) ?: throw IllegalStateException("File padhi nahi ja saki")
    input.use { source -> out.outputStream().use { target -> source.copyTo(target) } }
    out
}

private var partialPlayer: MediaPlayer? = null
private val playbackHandler = Handler(Looper.getMainLooper())
private fun playPartial(file: File, chunksDone: Int) {
    runCatching {
        partialPlayer?.release()
        val player = MediaPlayer()
        partialPlayer = player
        player.setDataSource(file.absolutePath)
        player.setOnPreparedListener { media ->
            val seekMs = ((chunksDone - 3).coerceAtLeast(0) * 12_000).coerceAtMost(media.duration)
            media.seekTo(seekMs)
            media.start()
            playbackHandler.postDelayed({ runCatching { media.stop(); media.release() } }, 25_000L)
        }
        player.prepareAsync()
    }
}

private fun playFile(context: Context, file: File) {
    runCatching {
        if (file.extension.equals("mp4", true)) {
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.files", file)
            context.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(uri, "video/mp4").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION))
        } else {
            MediaPlayer().apply { setDataSource(file.absolutePath); prepare(); start() }
        }
    }.onFailure { Toast.makeText(context, "Play failed: ${it.message}", Toast.LENGTH_LONG).show() }
}

private fun shareFile(context: Context, file: File) {
    runCatching {
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.files", file)
        val mime = if (file.extension.equals("mp4", true)) "video/mp4" else "audio/wav"
        val intent = Intent(Intent.ACTION_SEND).apply { type = mime; putExtra(Intent.EXTRA_STREAM, uri); addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) }
        context.startActivity(Intent.createChooser(intent, "Dub share karo"))
    }
}

private fun shareLog(context: Context, log: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_SEND).apply { type = "text/plain"; putExtra(Intent.EXTRA_SUBJECT, "DubStudio log"); putExtra(Intent.EXTRA_TEXT, log.takeLast(100_000)) }
        context.startActivity(Intent.createChooser(intent, "Log share karo"))
    }
}

private fun formatTime(ms: Long): String {
    val seconds = (ms / 1000L).coerceAtLeast(0)
    return "%02d:%02d".format(seconds / 60, seconds % 60)
}

private fun formatDuration(context: Context, sourcePath: String): String = runCatching {
    MediaMetadataRetriever().use { retriever ->
        retriever.setDataSource(sourcePath)
        formatTime(retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L)
    }
}.getOrDefault("--:--")
