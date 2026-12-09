package com.example.ucp2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SkemaGelap = darkColorScheme(
    primary = Oranye,
    onPrimary = Color.White,
    secondary = HijauBadge,
    tertiary = BiruBadge,
    background = BgDasar,
    onBackground = TeksUtama,
    surface = HeaderBg,
    onSurface = TeksUtama,
    surfaceVariant = CardStart,
    onSurfaceVariant = TeksRedup,
    outline = BorderColor,
    error = MerahError,
    onError = Color.White
)

// Parameter darkTheme dan dynamicColor dibiarkan agar MainActivity tidak perlu diubah,
// tetapi tampilan dibuat selalu gelap.
@Composable
fun Ucp2Theme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SkemaGelap,
        typography = Typography,
        content = content
    )
}
