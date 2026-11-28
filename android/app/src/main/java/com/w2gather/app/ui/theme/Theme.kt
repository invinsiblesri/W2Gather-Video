package com.w2gather.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF3B82F6),
    secondary = Color(0xFFEF4444),
    background = Color(0xFF0A0E1A),
    surface = Color(0x33FFFFFF),
    onPrimary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
    tertiary = Color(0xFF60A5FA),
)

@Composable
fun W2GatherTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors, content = content)
}
