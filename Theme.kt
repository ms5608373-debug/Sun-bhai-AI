package com.sunbhai.ai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DarkBackground = Color(0xFF0A0E17)
val SurfaceCard = Color(0xFF131B2E)
val NeonCyan = Color(0xFF00F0FF)
val NeonPurple = Color(0xFF7B2CBF)
val TextPrimary = Color(0xFFF1F5F9)
val TextSecondary = Color(0xFF94A3B8)

private val SunBhaiDarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    secondary = NeonPurple,
    background = DarkBackground,
    surface = SurfaceCard,
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun SunBhaiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SunBhaiDarkColorScheme,
        content = content
    )
}
