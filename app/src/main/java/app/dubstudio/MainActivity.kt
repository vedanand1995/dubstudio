package app.dubstudio

import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Bundle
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
        Text(
            "Video ya audio daalo, language chuno - dubbed audio banta hai.",
            style = MaterialTheme.typography.bodyMedium,
        )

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

        Text("Dub kis awaaz me", style = MaterialTheme.typography.titleSmall)
        if (voices.isEmpty()) {
            Text("models.json me koi voice nahi mili", style = MaterialTheme.typography.bodySmall)
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(voices) { voice ->
                FilterChip(
                    selected = voiceId == voice.id,
                    onClick = { voiceId = voice.id },
                    label = { Text(voice.label) },
                )
            }
        }

        OutlinedButton(
            onClick = { picker.launch(arrayOf("video/*", "audio/*")) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(if (picked == null) "File chuno" else "Doosri file chuno")
        }
        picked?.let {
            Text("Chuni hui file: ${it.name}", style = MaterialTheme.typography.bodySmall)
        }

        Button(
            onClick = {
                val file = picked ?: return@Button
                if (Build.VERSION.SDK_INT >= 33) permission.launch("android.permission.POST_NOTIFICATIONS")
                DubService.start(context = context, source = file, voiceId = voiceId, lang = sourceLang)
            },
            enabled = picked != null && target.isNotEmpty() && !state.running && !preparing,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Dub shuru karo")
        }

        if (state.running || state.percent > 0 || state.error != null) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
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
