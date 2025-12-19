package id.antasari.p8_multimedia_230104040118.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.text.googlefonts.Font
import id.antasari.p8_multimedia_230104040118.R
import androidx.compose.material3.lightColorScheme

private val LightColors = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = Color.White,
    secondary = BlueSecondary,
    onSecondary = TextPrimary,
    background = BgCream,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    outline = TextSecondary.copy(alpha = 0.3f)
)

private val poppins = FontFamily(
    Font(
        googleFont = GoogleFont("Poppins"),
        fontProvider = androidx.compose.ui.text.googlefonts.GoogleFont.Provider(
            providerAuthority = "com.google.android.gms.fonts",
            providerPackage = "com.google.android.gms",
            certificates = R.array.com_google_android_gms_fonts_certs
        ),
        weight = FontWeight.W400
    ),
    Font(
        googleFont = GoogleFont("Poppins"),
        fontProvider = androidx.compose.ui.text.googlefonts.GoogleFont.Provider(
            providerAuthority = "com.google.android.gms.fonts",
            providerPackage = "com.google.android.gms",
            certificates = R.array.com_google_android_gms_fonts_certs
        ),
        weight = FontWeight.W600
    ),
    Font(
        googleFont = GoogleFont("Poppins"),
        fontProvider = androidx.compose.ui.text.googlefonts.GoogleFont.Provider(
            providerAuthority = "com.google.android.gms.fonts",
            providerPackage = "com.google.android.gms",
            certificates = R.array.com_google_android_gms_fonts_certs
        ),
        weight = FontWeight.W700
    )
)

private val AppTypography = Typography(
    titleLarge = TextStyle(fontFamily = poppins, fontWeight = FontWeight.W700, fontSize = 24.sp, lineHeight = 30.sp),
    titleMedium = TextStyle(fontFamily = poppins, fontWeight = FontWeight.W600, fontSize = 18.sp, lineHeight = 24.sp),
    titleSmall = TextStyle(fontFamily = poppins, fontWeight = FontWeight.W600, fontSize = 14.sp, lineHeight = 20.sp),
    bodyLarge = TextStyle(fontFamily = poppins, fontWeight = FontWeight.W400, fontSize = 16.sp, lineHeight = 22.sp),
    bodyMedium = TextStyle(fontFamily = poppins, fontWeight = FontWeight.W400, fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontFamily = poppins, fontWeight = FontWeight.W400, fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = TextStyle(fontFamily = poppins, fontWeight = FontWeight.W600, fontSize = 14.sp, lineHeight = 20.sp),
)

@Composable
fun P8MultimediaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        content = content
    )
}
