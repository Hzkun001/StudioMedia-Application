package id.antasari.p8_multimedia_230104040118.util

import android.content.Context
import android.media.MediaMetadataRetriever
import java.io.File
import java.util.Locale

data class AudioFileData(
    val file: File,
    val name: String,
    val durationMs: Long,
    val sizeBytes: Long
) {
    val durationText: String get() = formatDuration(durationMs)
    val sizeText: String get() = formatSize(sizeBytes)
}

object FileManagerUtility {

    fun listAudioFiles(context: Context): List<AudioFileData> {
        val dir = context.filesDir
        val files = dir.listFiles()
            ?.filter { it.isFile && it.extension.lowercase(Locale.US) == "mp4" }
            ?.sortedByDescending { it.lastModified() }
            ?: emptyList()

        return files.map { f ->
            AudioFileData(
                file = f,
                name = f.nameWithoutExtension,
                durationMs = getAudioDurationMs(f),
                sizeBytes = f.length()
            )
        }
    }

    fun renameFile(file: File, newBaseName: String): File? {
        val safeName = newBaseName.trim()
        if (safeName.isBlank()) return null
        val newFile = File(file.parentFile, "$safeName.${file.extension}")
        if (newFile.exists()) return null
        return if (file.renameTo(newFile)) newFile else null
    }

    fun deleteFile(file: File): Boolean = runCatching { file.delete() }.getOrDefault(false)

    private fun getAudioDurationMs(file: File): Long {
        val mmr = MediaMetadataRetriever()
        return try {
            mmr.setDataSource(file.absolutePath)
            mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
        } catch (_: Exception) {
            0L
        } finally {
            runCatching { mmr.release() }
        }
    }
}

private fun formatDuration(ms: Long): String {
    val totalSec = (ms / 1000).toInt()
    val m = totalSec / 60
    val s = totalSec % 60
    return String.format(Locale.US, "%02d:%02d", m, s)
}

private fun formatSize(bytes: Long): String {
    val kb = bytes / 1024.0
    val mb = kb / 1024.0
    return if (mb >= 1) String.format(Locale.US, "%.2f MB", mb)
    else String.format(Locale.US, "%.0f KB", kb)
}
