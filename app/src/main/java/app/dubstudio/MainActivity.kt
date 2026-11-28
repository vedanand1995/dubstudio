package app.dubstudio

import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.dubstudio.pipeline.ModelStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DubScreen()
                }
            }
        }
    }
}

private val SOURCE_LANGUAGES = listOf(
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

@Composable
private fun DubScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val state by DubEngine.state.collectAsStateWithLifecycle()

    val store = remember { ModelStore(context) }
    val voices = remember { runCatching { store.manifest().voices }.getOrDefault(emptyList()) }
    var sourceLang by remember { mutableStateOf("en") }
    var voiceId by remember { mutableStateOf(voices.firstOrNull()?.id ?: "") }
    var picked by remember { mutableStateOf<File?>(null) }
    var preparing by remember { mutableStateOf(false) }
    var musicMix by remember { mutableStateOf(18f) }
    var showLog by remember { mutableStateOf(false) }
    var pendingOutput by remember { mutableStateOf<File?>(null) }

    LaunchedEffect(Unit) {
        val lastLine = withContext(Dispatchers.IO) { DubLog(context).lastLine() }
        if (lastLine != null) DubEngine.update { it.copy(lastLog = lastLine) }
    }

    val saveOutput = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("audio/wav")
    ) { uri: Uri? ->
        val file = pendingOutput
        pendingOutput = null
        if (uri != null && file != null) {
            scope.launch {
                val error = runCatching {
                    withContext(Dispatchers.IO) {
                        context.contentResolver.openOutputStream(uri)?.use { out ->
                            file.inputStream().use { it.copyTo(out) }
                        } ?: throw IllegalStateException("Could not open the selected destination")
                    }
                }.exceptionOrNull()
                Toast.makeText(
                    context,
                    if (error == null) "Saved" else "Save failed: ${error.message}",
                    Toast.LENGTH_LONG,
                ).show()
            }
        }
    }

    val permission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            preparing = true
            try {
                picked = copyToCache(context, uri)
            } finally {
                preparing = false
            }
        }
    }

    val target = voices.firstOrNull { it.id == voiceId }?.code.orEmpty()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("DubStudio", style = MaterialTheme.typography.headlineMedium)
        if (state.running) {
            LinearProgressIndicator(
                progress = { state.percent / 100f },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        Text(
            "Video ya audio daalo, language chuno - dubbed audio banta hai.",
            style = MaterialTheme.typography.bodyMedium,
        )
        state.lastLog?.let { lastLine ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(lastLine, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    TextButton(onClick = { showLog = true }) { Text("Live log") }
                }
            }
        }

        Text("Source ki bhasha", style = MaterialTheme.typography.titleSmall)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SOURCE_LANGUAGES) { (code, label) ->
                FilterChip(
                    selected = sourceLang == code,
                    onClick = { sourceLang = code },
                    label = { Text(label) },
                )
            }
        }

        Text("Mahila voice", style = MaterialTheme.typography.titleSmall)
        val femaleVoices = voices.filter { it.label.contains("female", ignoreCase = true) }
        val maleVoices = voices.filter { it.label.contains("male", ignoreCase = true) && !it.label.contains("female", ignoreCase = true) }
        if (voices.isEmpty()) {
            Text("models.json me koi voice nahi mili", style = MaterialTheme.typography.bodySmall)
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(femaleVoices) { voice ->
                FilterChip(
                    selected = voiceId == voice.id,
                    onClick = { voiceId = voice.id },
                    label = { Text(voice.label) },
                )
            }
        }
        Text("Purush voice", style = MaterialTheme.typography.titleSmall)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(maleVoices) { voice ->
                FilterChip(
                    selected = voiceId == voice.id,
                    onClick = { voiceId = voice.id },
                    label = { Text(voice.label) },
                )
            }
        }

        Text("Original audio mix: ${musicMix.toInt()}% (vocal removal nahi)", style = MaterialTheme.typography.titleSmall)
        Slider(
            value = musicMix,
            onValueChange = { musicMix = it },
            valueRange = 0f..50f,
            steps = 49,
        )

        OutlinedButton(
            onClick = { picker.launch(arrayOf("video/*", "audio/*")) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            if (preparing) CircularProgressIndicator()
            else Text(if (picked == null) "File chuno" else "Doosri file chuno")
        }
        picked?.let {
            Text("Chuni hui file: ${it.name}", style = MaterialTheme.typography.bodySmall)
        }

        Button(
            onClick = {
                val file = picked ?: return@Button
                if (Build.VERSION.SDK_INT >= 33) permission.launch("android.permission.POST_NOTIFICATIONS")
                DubService.start(
                    context = context,
                    source = file,
                    voiceId = voiceId,
                    lang = sourceLang,
                    mixPercent = musicMix.toInt(),
                )
            },
            enabled = picked != null && target.isNotEmpty() && !state.running && !preparing,
            modifier = Modifier.fillMaxWidth(),
        ) {
            if (state.running) CircularProgressIndicator()
            else Text("Dub shuru karo")
        }

        if (state.running || state.percent > 0 || state.error != null) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (state.running) CircularProgressIndicator()
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            state.stage,
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier.weight(1f),
                        )
                        Text("${state.percent}%", style = MaterialTheme.typography.titleSmall)
                    }
                    LinearProgressIndicator(
                        progress = { state.percent / 100f },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    state.error?.let {
                        Text("Error: $it", style = MaterialTheme.typography.bodySmall)
                    }
                    if (state.running) {
                        OutlinedButton(
                            onClick = {
                                context.startService(
                                    Intent(context, DubService::class.java)
                                        .setAction(DubService.ACTION_CANCEL)
                                )
                            }
                        ) { Text("Cancel") }
                    }
                }
            }
        }

        state.outputPath?.let { path ->
            val file = File(path)
            if (file.exists()) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text("Dubbed audio taiyaar", style = MaterialTheme.typography.titleSmall)
                        Text(
                            "${file.name} - ${file.length() / 1024 / 1024} MB",
                            style = MaterialTheme.typography.bodySmall,
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = { playFile(file) }) { Text("Suno") }
                            OutlinedButton(onClick = { shareFile(context, file) }) { Text("Share") }
                            OutlinedButton(
                                onClick = {
                                    pendingOutput = file
                                    saveOutput.launch(file.name)
                                }
                            ) { Text("Save as") }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Pehli baar models download hote hain (speech ~155 MB, voice ~65 MB). " +
                "Uske baad sab kuch phone par, bina internet aur bina kharch.",
            style = MaterialTheme.typography.bodySmall,
        )
    }

    if (showLog) {
        AlertDialog(
            onDismissRequest = { showLog = false },
            title = { Text("DubStudio live log") },
            text = {
                Text(
                    DubLog(context).readAll().takeLast(16000).ifBlank { "Abhi koi log nahi hai." },
                    modifier = Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState()),
                    style = MaterialTheme.typography.bodySmall,
                )
            },
            confirmButton = { TextButton(onClick = { showLog = false }) { Text("Close") } },
            dismissButton = {
                Row {
                    TextButton(onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                        clipboard.setPrimaryClip(android.content.ClipData.newPlainText("DubStudio log", DubLog(context).readAll()))
                        Toast.makeText(context, "Log copied", Toast.LENGTH_SHORT).show()
                    }) { Text("Copy") }
                    TextButton(onClick = { shareLog(context, DubLog(context).readAll()) }) { Text("Share") }
                }
            },
        )
    }
}

private suspend fun copyToCache(context: Context, uri: Uri): File = withContext(Dispatchers.IO) {
    val out = File(context.cacheDir, "input-${System.currentTimeMillis()}.bin")
    val input = context.contentResolver.openInputStream(uri)
        ?: throw IllegalStateException("File padhi nahi ja saki")
    input.use { source ->
        out.outputStream().use { target -> source.copyTo(target) }
    }
    out
}

private fun playFile(file: File) {
    runCatching {
        MediaPlayer().apply {
            setDataSource(file.absolutePath)
            prepare()
            start()
        }
    }
}

private fun shareFile(context: Context, file: File) {
    runCatching {
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.files", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "audio/wav"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Dub share karo"))
    }
}

private fun shareLog(context: Context, log: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "DubStudio log")
            putExtra(Intent.EXTRA_TEXT, log.takeLast(100_000))
        }
        context.startActivity(Intent.createChooser(intent, "Log share karo"))
    }
}
