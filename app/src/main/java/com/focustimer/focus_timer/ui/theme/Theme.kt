package com.focustimer.focus_timer.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1565C0),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD1E4FF),
    onPrimaryContainer = Color(0xFF001D36),
    secondary = Color(0xFF546E7A),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCFE5F0),
    onSecondaryContainer = Color(0xFF0E1D24),
    tertiary = Color(0xFF6D5E7B),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF5D9FF),
    onTertiaryContainer = Color(0xFF271433),
    error = Color(0xFFBA1A1A),
    background = Color(0xFFFAFCFF),
    onBackground = Color(0xFF1A1C1E),
    surface = Color(0xFFFAFCFF),
    onSurface = Color(0xFF1A1C1E),
    surfaceVariant = Color(0xFFE0E3E9),
    onSurfaceVariant = Color(0xFF43474D),
    outline = Color(0xFF74777E),
    surfaceContainerHighest = Color(0xFFE1E2E5),
    surfaceContainerHigh = Color(0xFFE7E8EB),
    surfaceContainer = Color(0xFFEDEEF1),
    surfaceContainerLow = Color(0xFFF3F4F7),
    surfaceContainerLowest = Color.White,
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF9ECAFF),
    onPrimary = Color(0xFF003258),
    primaryContainer = Color(0xFF00497D),
    onPrimaryContainer = Color(0xFFD1E4FF),
    secondary = Color(0xFFB3C9D4),
    onSecondary = Color(0xFF1E333C),
    secondaryContainer = Color(0xFF354A53),
    onSecondaryContainer = Color(0xFFCFE5F0),
    tertiary = Color(0xFFD9BDE6),
    onTertiary = Color(0xFF3D2B4A),
    tertiaryContainer = Color(0xFF544161),
    onTertiaryContainer = Color(0xFFF5D9FF),
    error = Color(0xFFFFB4AB),
    background = Color(0xFF1A1C1E),
    onBackground = Color(0xFFE3E2E6),
    surface = Color(0xFF1A1C1E),
    onSurface = Color(0xFFE3E2E6),
    surfaceVariant = Color(0xFF43474D),
    onSurfaceVariant = Color(0xFFC3C6CD),
    outline = Color(0xFF8D9198),
    surfaceContainerHighest = Color(0xFF33363A),
    surfaceContainerHigh = Color(0xFF2A2D31),
    surfaceContainer = Color(0xFF1E2125),
    surfaceContainerLow = Color(0xFF1A1C1E),
    surfaceContainerLowest = Color(0xFF0E1114),
)

@Composable
fun FocusTimerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
