package id.antasari.p8_multimedia_230104040118.ui.player

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import id.antasari.p8_multimedia_230104040118.ui.home.PlayAudioCard
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import id.antasari.p8_multimedia_230104040118.ui.Screen
import id.antasari.p8_multimedia_230104040118.ui.theme.*
import id.antasari.p8_multimedia_230104040118.util.AudioFileData
import id.antasari.p8_multimedia_230104040118.util.FileManagerUtility
import java.io.File
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AudioPlayerScreen(
    onBack: () -> Unit,
    audioPathEncoded: String
) {
    val context = androidx.compose.ui.platform.LocalContext.current

    // Feature accent (PINK) dari HomeTokens
    val accent = PlayAudioCard.accent
    val tintSurface = PlayAudioCard.surface

    var files by remember { mutableStateOf(FileManagerUtility.listAudioFiles(context)) }
    fun refresh() { files = FileManagerUtility.listAudioFiles(context) }

    val decodedPath = remember(audioPathEncoded) { Uri.decode(audioPathEncoded) }
    var currentFile by remember(decodedPath, files) {
        mutableStateOf(
            files.firstOrNull { it.file.absolutePath == decodedPath }
                ?: files.firstOrNull()
        )
    }

    val player = remember { ExoPlayer.Builder(context).build() }
    DisposableEffect(Unit) { onDispose { player.release() } }

    fun playFile(file: File) {
        player.setMediaItem(MediaItem.fromUri(Uri.fromFile(file)))
        player.prepare()
        player.playWhenReady = true
    }

    LaunchedEffect(currentFile?.file?.absolutePath) {
        currentFile?.let { playFile(it.file) }
    }

    var isPlaying by remember { mutableStateOf(false) }
    var durationMs by remember { mutableStateOf(0L) }
    var positionMs by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {
        while (true) {
            isPlaying = player.isPlaying
            durationMs = player.duration.coerceAtLeast(0L)
            positionMs = player.currentPosition.coerceAtLeast(0L)
            delay(250)
        }
    }

    var showDeleteFor by remember { mutableStateOf<AudioFileData?>(null) }
    var showRenameFor by remember { mutableStateOf<AudioFileData?>(null) }

    Scaffold(
        containerColor = BgCream,
        topBar = {
            TopAppBar(
                title = { Text(Screen.AudioPlayer.title, fontWeight = FontWeight.SemiBold) },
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
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            /* ===== NOW PLAYING ===== */
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(containerColor = tintSurface)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text(
                        "Now Playing",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextSecondary
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        currentFile?.name ?: "(tidak ada)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "${formatTime(positionMs)} / ${formatTime(durationMs)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )

                    Spacer(Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(
                            modifier = Modifier.weight(1f),
                            onClick = { if (player.isPlaying) player.pause() else player.play() },
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = accent,
                                contentColor = Color.White
                            )
                        ) {
                            Icon(
                                if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = null
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isPlaying) "Pause" else "Play")
                        }

                        OutlinedButton(
                            onClick = { player.seekTo(0); player.play() },
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = accent
                            ),
                            border = ButtonDefaults.outlinedButtonBorder.copy(
                                brush = androidx.compose.ui.graphics.SolidColor(accent.copy(alpha = 0.55f))
                            )
                        ) {
                            Icon(Icons.Default.RestartAlt, null, tint = accent)
                            Spacer(Modifier.width(6.dp))
                            Text("Restart", color = accent)
                        }
                    }
                }
            }

            /* ===== SEEK ===== */
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        "Seek",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    Spacer(Modifier.height(8.dp))

                    val max = (durationMs / 1000f).coerceAtLeast(1f)
                    Slider(
                        value = (positionMs / 1000f).coerceIn(0f, max),
                        onValueChange = { player.seekTo((it * 1000).toLong()) },
                        valueRange = 0f..max,
                        colors = SliderDefaults.colors(
                            thumbColor = accent,
                            activeTrackColor = accent,
                            inactiveTrackColor = accent.copy(alpha = 0.18f)
                        )
                    )
                }
            }

            /* ===== LIST HEADER ===== */
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Daftar Rekaman",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(Modifier.weight(1f))
                AssistChip(
                    onClick = { refresh() },
                    label = { Text("Refresh") },
                    colors = AssistChipDefaults.assistChipColors(
                        labelColor = accent
                    ),
                )
            }

            if (files.isEmpty()) {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Tidak ada file rekaman.", color = TextSecondary)
                    }
                }
            } else {
                files.forEach { item ->
                    AudioListItemCard(
                        item = item,
                        isCurrent = currentFile?.file?.absolutePath == item.file.absolutePath,
                        accent = accent,
                        surfaceTint = tintSurface,
                        onClick = { currentFile = item },
                        onRename = { showRenameFor = item },
                        onDelete = { showDeleteFor = item }
                    )
                }
            }
        }
    }

    /* ===== DIALOGS ===== */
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
                Button(
                    onClick = {
                        val renamed = FileManagerUtility.renameFile(item.file, newName)
                        showRenameFor = null
                        refresh()
                        renamed?.let {
                            if (currentFile?.file?.absolutePath == item.file.absolutePath) {
                                currentFile = files.firstOrNull { f -> f.file.absolutePath == it.absolutePath }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accent, contentColor = Color.White)
                ) { Text("Simpan") }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { showRenameFor = null },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = accent),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = androidx.compose.ui.graphics.SolidColor(accent.copy(alpha = 0.55f))
                    )
                ) { Text("Batal") }
            }
        )
    }

    showDeleteFor?.let { item ->
        AlertDialog(
            onDismissRequest = { showDeleteFor = null },
            title = { Text("Hapus File?") },
            text = { Text("Yakin ingin menghapus: ${item.file.name}?") },
            confirmButton = {
                Button(
                    onClick = {
                        val deletingCurrent = currentFile?.file?.absolutePath == item.file.absolutePath
                        FileManagerUtility.deleteFile(item.file)
                        showDeleteFor = null
                        refresh()

                        if (deletingCurrent) {
                            currentFile = files.firstOrNull()
                            if (currentFile == null) player.stop()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accent, contentColor = Color.White)
                ) { Text("Hapus") }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { showDeleteFor = null },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = accent),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = androidx.compose.ui.graphics.SolidColor(accent.copy(alpha = 0.55f))
                    )
                ) { Text("Batal") }
            }
        )
    }
}

@Composable
private fun AudioListItemCard(
    item: AudioFileData,
    isCurrent: Boolean,
    accent: Color,
    surfaceTint: Color,
    onClick: () -> Unit,
    onRename: () -> Unit,
    onDelete: () -> Unit
) {
    val container = if (isCurrent) surfaceTint else MaterialTheme.colorScheme.surface
    val border = if (isCurrent) BorderStroke(1.dp, accent.copy(alpha = 0.55f)) else null

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = container),
        elevation = CardDefaults.cardElevation(if (isCurrent) 3.dp else 1.dp), // ✅ shadow tipis (tidak blur)
        border = border, // ✅ highlight rapi
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(14.dp)) {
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

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = onRename) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit", tint = accent)
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.DeleteOutline, contentDescription = "Delete", tint = accent)
                }
            }
        }
    }
}
private fun formatTime(ms: Long): String {
    val totalSec = (ms / 1000).toInt()
    val m = totalSec / 60
    val s = totalSec % 60
    return "%02d:%02d".format(m, s)
}
