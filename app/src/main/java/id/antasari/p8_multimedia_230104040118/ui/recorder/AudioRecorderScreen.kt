package id.antasari.p8_multimedia_230104040118.ui.recorder

import android.Manifest
import android.media.MediaRecorder
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.antasari.p8_multimedia_230104040118.ui.Screen
import id.antasari.p8_multimedia_230104040118.ui.theme.*
import id.antasari.p8_multimedia_230104040118.util.AudioFileData
import id.antasari.p8_multimedia_230104040118.util.FileManagerUtility
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AudioRecorderScreen(
    onBack: () -> Unit,
    onNavigateToPlayer: (String) -> Unit = {}
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val scroll = rememberScrollState()

    var hasPermission by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> hasPermission = granted }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    var recorder: MediaRecorder? by remember { mutableStateOf(null) }
    var isRecording by remember { mutableStateOf(false) }

    var files by remember { mutableStateOf(FileManagerUtility.listAudioFiles(context)) }
    fun refresh() { files = FileManagerUtility.listAudioFiles(context) }

    var showRenameFor by remember { mutableStateOf<AudioFileData?>(null) }
    var showDeleteFor by remember { mutableStateOf<AudioFileData?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            runCatching { recorder?.release() }
            recorder = null
        }
    }

    @RequiresApi(Build.VERSION_CODES.S)
    fun startRecording() {
        if (!hasPermission) return
        val outFile = File(context.filesDir, "rec_${System.currentTimeMillis()}.mp4")
        val r = MediaRecorder(context).apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setAudioEncodingBitRate(128000)
            setAudioSamplingRate(44100)
            setOutputFile(outFile.absolutePath)
            prepare()
            start()
        }
        recorder = r
        isRecording = true
    }

    fun stopRecording() {
        val r = recorder ?: return
        runCatching { r.stop() }
        runCatching { r.release() }
        recorder = null
        isRecording = false
        refresh()
    }

    Scaffold(
        containerColor = BgCream,
        topBar = {
            TopAppBar(
                title = { Text(Screen.AudioRecorder.title, fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(scroll),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            RecorderHeroCard(
                isRecording = isRecording,
                hasPermission = hasPermission,
                onToggle = {
                    if (isRecording) stopRecording()
                    else startRecording()
                }
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Rekaman Terbaru",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(Modifier.weight(1f))
                AssistChip(onClick = { refresh() }, label = { Text("Refresh") })
            }

            if (files.isEmpty()) {
                EmptyStateCard()
            } else {
                files.forEach { item ->
                    AudioFileCard(
                        item = item,
                        onClick = {
                            val encoded = Uri.encode(item.file.absolutePath)
                            onNavigateToPlayer(Screen.AudioPlayer.createRoute(encoded))
                        },
                        onEdit = { showRenameFor = item },
                        onDelete = { showDeleteFor = item }
                    )
                }
            }
        }
    }

    // Rename dialog
    showRenameFor?.let { item ->
        var newName by remember { mutableStateOf(item.name) }
        AlertDialog(
            onDismissRequest = { showRenameFor = null },
            title = { Text("Rename File") },
            text = {
                OutlinedTextField(
                    value = newName,
                    onValueChange = { newName = it },
                    singleLine = true,
                    label = { Text("Nama baru") }
                )
            },
            confirmButton = {
                Button(onClick = {
                    FileManagerUtility.renameFile(item.file, newName)
                    showRenameFor = null
                    refresh()
                }) { Text("Simpan") }
            },
            dismissButton = {
                OutlinedButton(onClick = { showRenameFor = null }) { Text("Batal") }
            }
        )
    }

    // Delete dialog
    showDeleteFor?.let { item ->
        AlertDialog(
            onDismissRequest = { showDeleteFor = null },
            title = { Text("Hapus File?") },
            text = { Text("Yakin ingin menghapus: ${item.file.name}?") },
            confirmButton = {
                Button(onClick = {
                    FileManagerUtility.deleteFile(item.file)
                    showDeleteFor = null
                    refresh()
                }) { Text("Hapus") }
            },
            dismissButton = {
                OutlinedButton(onClick = { showDeleteFor = null }) { Text("Batal") }
            }
        )
    }
}

@Composable
private fun RecorderHeroCard(
    isRecording: Boolean,
    hasPermission: Boolean,
    onToggle: () -> Unit
) {
    val accent = MaterialTheme.colorScheme.primary

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = accent.copy(alpha = 0.12f)
            ) {
                Box(
                    modifier = Modifier.size(56.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isRecording) Icons.Default.Stop else Icons.Default.Mic,
                        contentDescription = null,
                        tint = accent
                    )
                }
            }

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    text = if (isRecording) "Recording..." else "Ready to record",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (hasPermission) {
                        "Audio akan tersimpan ke internal app storage."
                    } else {
                        "Izin RECORD_AUDIO belum diberikan."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }

            Button(
                onClick = onToggle,
                enabled = hasPermission,
                shape = RoundedCornerShape(18.dp)
            ) {
                Icon(
                    imageVector = if (isRecording) Icons.Default.Stop else Icons.Default.Mic,
                    contentDescription = null
                )
                Spacer(Modifier.width(6.dp))
                Text(if (isRecording) "Stop" else "Start")
            }
        }
    }
}

@Composable
private fun EmptyStateCard() {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Belum ada rekaman.",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Tekan Start untuk mulai merekam.",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun AudioFileCard(
    item: AudioFileData,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val accent = MaterialTheme.colorScheme.primary

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    item.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "${item.durationText} • ${item.sizeText}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = accent)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.DeleteOutline, contentDescription = "Delete", tint = accent)
            }
        }
    }
}
