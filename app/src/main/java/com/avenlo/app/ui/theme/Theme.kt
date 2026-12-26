package com.avenlo.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Ink = Color(0xFF10131A)
val Mist = Color(0xFFE9EDF4)
val Muted = Color(0xFF9CA7B8)
val Violet = Color(0xFFB8A7FF)
val Aqua = Color(0xFF9DDDD7)

@Composable
fun AvenloTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Violet, onPrimary = Ink, secondary = Aqua, onSecondary = Ink,
        background = Ink, onBackground = Mist, surface = Color(0xFF191F2A),
        onSurface = Mist, surfaceVariant = Color(0xFF252D3A), onSurfaceVariant = Muted,
        outline = Color(0xFF485365)
    ), content = content)
}