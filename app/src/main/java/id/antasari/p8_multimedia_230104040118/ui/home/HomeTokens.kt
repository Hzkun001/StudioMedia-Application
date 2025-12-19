package id.antasari.p8_multimedia_230104040118.ui.home

import androidx.compose.ui.graphics.Color

data class ModernCardStyle(
    val accent: Color,
    val surface: Color
)

val RecordCard = ModernCardStyle(
    accent = Color(0xFF7C3AED),
    surface = Color(0xFFF5F3FF)
)

val PlayAudioCard = ModernCardStyle(
    accent = Color(0xFFEC4899),
    surface = Color(0xFFFFF1F7)
)

val PlayVideoCard = ModernCardStyle(
    accent = Color(0xFFF59E0B),
    surface = Color(0xFFFFFBEB)
)

val CameraCard = ModernCardStyle(
    accent = Color(0xFF10B981),
    surface = Color(0xFFECFDF5)
)
