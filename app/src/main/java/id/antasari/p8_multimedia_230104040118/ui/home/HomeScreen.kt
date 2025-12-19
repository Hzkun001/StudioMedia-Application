package id.antasari.p8_multimedia_230104040118.ui.home

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.antasari.p8_multimedia_230104040118.R
import id.antasari.p8_multimedia_230104040118.ui.Screen
import id.antasari.p8_multimedia_230104040118.ui.home.components.*
import id.antasari.p8_multimedia_230104040118.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    val scrollState = rememberScrollState()

    val infinite = rememberInfiniteTransition(label = "headerGradient")
    val t by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "t"
    )

    val headerGradient = Brush.linearGradient(
        colors = listOf(
            PurplePrimary.copy(alpha = 0.92f),
            BlueSecondary.copy(alpha = 0.86f),
            PinkAccent.copy(alpha = 0.72f)
        ),
        start = Offset(0f, 0f),
        end = Offset(
            1200f * (0.45f + t),
            900f * (0.35f + (1f - t))
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCream)
            .verticalScroll(scrollState)
    ) {
        // ===== HEADER =====
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(headerGradient)
        ) {
            Box(
                modifier = Modifier
                    .size(260.dp)
                    .offset(x = (-90).dp, y = 10.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.10f))
            )
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 70.dp, y = (-30).dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.08f))
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.White.copy(alpha = 0.08f), Color.Transparent)
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                GlassSurface(
                    modifier = Modifier.size(108.dp),
                    shape = CircleShape
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_multimedia),
                        contentDescription = "App Logo",
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(Modifier.height(14.dp))

                Text(
                    text = "Smart Media",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = SurfaceWhite
                    )
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Record • Play • Capture",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = SurfaceWhite.copy(alpha = 0.92f)
                    )
                )
            }
        }

        // ===== HERO (overlap) =====
        HeroCard(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .height(190.dp)
                .offset(y = (-34).dp)
        )

        // ===== GRID =====
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .offset(y = (-14).dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = "Quick Actions",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary
                    )
                    Text(
                        text = "Akses cepat fitur multimedia",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
                AssistChip(onClick = { }, label = { Text("v1.0") })
            }

            Spacer(Modifier.height(12.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                ModernMenuCard(
                    icon = Icons.Default.Mic,
                    title = "Record Audio",
                    subtitle = "Mic input",
                    style = RecordCard,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(Screen.AudioRecorder.route) }
                )

                ModernMenuCard(
                    icon = Icons.Default.PlayArrow,
                    title = "Play Audio",
                    subtitle = "ExoPlayer",
                    style = PlayAudioCard,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(Screen.AudioPlayer.route) }
                )
            }

            Spacer(Modifier.height(14.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                ModernMenuCard(
                    icon = Icons.Default.Videocam,
                    title = "Play Video",
                    subtitle = "Fullscreen",
                    style = PlayVideoCard,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(Screen.VideoPlayer.route) }
                )

                ModernMenuCard(
                    icon = Icons.Default.CameraAlt,
                    title = "Camera & Gallery",
                    subtitle = "Zoom & Save",
                    style = CameraCard,
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(Screen.CameraGallery.route) }
                )
            }

            Spacer(Modifier.height(22.dp))

            val footerStyle = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 15.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Studio Hzkun Media", style = footerStyle)
                Text("Aplikasi Pintar Multimedia", style = footerStyle.copy(fontWeight = FontWeight.Bold))

            }
        }

        Spacer(Modifier.height(18.dp))
    }
}
