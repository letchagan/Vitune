package app.vitune.desktop.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** Apple Music / macOS Sequoia inspired dark palette. */
object Palette {
    val Accent = Color(0xFFFA2D48)
    val Violet = Accent
    val Pink = Color(0xFFFF375F)
    val Cyan = Color(0xFF0A84FF)

    val Background = Color(0xFF000000)
    val Panel = Color(0xFF1C1C1E)
    val PanelRaised = Color(0xFF2C2C2E)
    val PanelHover = Color(0xFF3A3A3C)
    val Outline = Color(0xFF38383A)

    val TextPrimary = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFF98989F)
    val TextMuted = Color(0xFF636366)

    val AccentGradient = Brush.linearGradient(listOf(Color(0xFFFA2D48), Color(0xFFFF375F)))

    /** Colourful tiles for "browse" genres and playlist placeholders. */
    val TileColors = listOf(
        Color(0xFFFA2D48), Color(0xFFFF375F), Color(0xFFFF9F0A), Color(0xFF30D158),
        Color(0xFF0A84FF), Color(0xFFBF5AF2), Color(0xFF5E5CE6), Color(0xFFFFD60A),
        Color(0xFF64D2FF), Color(0xFFFF453A), Color(0xFF32ADE6), Color(0xFFFF2D55)
    )

    fun tileColorFor(key: String): Color = TileColors[(key.hashCode() and 0x7fffffff) % TileColors.size]
}

private val ColorScheme = darkColorScheme(
    primary = Palette.Accent,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF4A121C),
    onPrimaryContainer = Color(0xFFFFD9DF),
    secondary = Palette.Pink,
    onSecondary = Color.White,
    tertiary = Palette.Cyan,
    background = Palette.Background,
    onBackground = Palette.TextPrimary,
    surface = Palette.Panel,
    onSurface = Palette.TextPrimary,
    surfaceVariant = Palette.PanelRaised,
    onSurfaceVariant = Palette.TextSecondary,
    surfaceContainerLowest = Palette.Background,
    surfaceContainerLow = Palette.Panel,
    surfaceContainer = Palette.Panel,
    surfaceContainerHigh = Palette.PanelRaised,
    surfaceContainerHighest = Palette.PanelHover,
    outline = Palette.Outline,
    outlineVariant = Palette.Outline,
    error = Color(0xFFFF453A),
    errorContainer = Color(0xFF4A1622),
    onErrorContainer = Color(0xFFFFD9DE)
)

private val AppTypography = Typography().let { base ->
    base.copy(
        displaySmall = base.displaySmall.copy(fontWeight = FontWeight.Black, letterSpacing = (-1).sp),
        headlineLarge = base.headlineLarge.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.5).sp),
        headlineMedium = base.headlineMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.5).sp),
        headlineSmall = base.headlineSmall.copy(fontWeight = FontWeight.Bold),
        titleLarge = base.titleLarge.copy(fontWeight = FontWeight.Bold),
        titleMedium = base.titleMedium.copy(fontWeight = FontWeight.SemiBold),
        labelSmall = base.labelSmall.copy(letterSpacing = 1.sp)
    )
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = ColorScheme, typography = AppTypography, content = content)
}

val SectionLabelStyle = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)

fun formatTime(ms: Long): String {
    val totalSeconds = (ms / 1000).coerceAtLeast(0)
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return if (hours > 0) "%d:%02d:%02d".format(hours, minutes, seconds)
    else "%d:%02d".format(minutes, seconds)
}

/** "1 hr 12 min" style total length for a list of songs. */
fun formatTotalDuration(totalMs: Long): String {
    val minutes = totalMs / 60_000
    return when {
        minutes >= 60 -> "${minutes / 60} hr ${minutes % 60} min"
        minutes > 0 -> "$minutes min"
        else -> "${(totalMs / 1000).coerceAtLeast(0)} sec"
    }
}
