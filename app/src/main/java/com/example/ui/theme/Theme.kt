package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val GameConsoleColorScheme = darkColorScheme(
    primary = StudioCobalt,
    onPrimary = Color(0xFF08101A),
    primaryContainer = Color(0xFF12364A),
    onPrimaryContainer = Color(0xFFBFF5FF),
    secondary = StudioAmber,
    onSecondary = Color(0xFF140D02),
    secondaryContainer = Color(0xFF3F2B08),
    onSecondaryContainer = Color(0xFFFFE599),
    tertiary = StudioEmerald,
    onTertiary = Color(0xFF041C11),
    tertiaryContainer = Color(0xFF0C3B27),
    onTertiaryContainer = Color(0xFFA7FFE0),
    background = StudioCanvas,
    onBackground = InkDark,
    surface = StudioCard,
    onSurface = InkDark,
    surfaceVariant = StudioCardMuted,
    onSurfaceVariant = InkMuted,
    surfaceContainerLow = ConsoleCarbon,
    surfaceContainer = StudioCard,
    surfaceContainerHigh = StudioCardMuted,
    outline = StudioBorder,
    error = StudioCrimson,
    onError = Color.White
)

val StudioShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(20.dp)
)

@Composable
fun PhoneForgeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GameConsoleColorScheme,
        typography = AppTypography,
        shapes = StudioShapes,
        content = content
    )
}
