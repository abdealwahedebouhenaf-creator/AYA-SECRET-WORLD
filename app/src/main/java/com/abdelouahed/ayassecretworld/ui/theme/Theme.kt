package com.abdelouahed.ayassecretworld.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AyaColors = darkColorScheme(
    primary = Color(0xFFFF72B6),
    secondary = Color(0xFFE9A3CE),
    background = Color(0xFF100914),
    surface = Color(0xFF32152F),
    onPrimary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun AyaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AyaColors,
        content = content
    )
}
