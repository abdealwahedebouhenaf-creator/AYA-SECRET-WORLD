package com.abdelouahed.ayassecretworld.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ObsidianBlack = Color(0xFF070709)
val MidnightCard = Color(0xFF121016)
val ElevatedCard = Color(0xFF1A1622)
val SoftRose = Color(0xFFFF7EB6)
val BrightPink = Color(0xFFFF4FA3)
val BlushMist = Color(0xFFFFC4DE)
val ParchmentCream = Color(0xFFF6EFE6)
val ParchmentInk = Color(0xFF1E1920)
val MutedText = Color(0xFFB8A9B4)
val BorderRose = Color(0x33FF7EB6)

private val AyaDarkScheme = darkColorScheme(
    primary = BrightPink,
    onPrimary = Color.White,
    secondary = SoftRose,
    onSecondary = ObsidianBlack,
    background = ObsidianBlack,
    onBackground = BlushMist,
    surface = MidnightCard,
    onSurface = BlushMist,
    surfaceVariant = ElevatedCard,
    onSurfaceVariant = MutedText,
    outline = BorderRose
)

@Composable
fun AyaSecretWorldTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AyaDarkScheme,
        content = content
    )
}
