package com.avenlo.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Ink = Color(0xFF0A0D14)
val Mist = Color(0xFFF1F3FA)
val Muted = Color(0xFFA0A9BB)
val Violet = Color(0xFFC3B4FF)
val Aqua = Color(0xFF9CE6DE)
val GlassBase = Color(0xFF171E2B)
val GlassRaised = Color(0xFF202A3A)

@Composable
fun AvenloTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Violet,
            onPrimary = Ink,
            secondary = Aqua,
            onSecondary = Ink,
            background = Ink,
            onBackground = Mist,
            surface = GlassBase,
            onSurface = Mist,
            surfaceVariant = GlassRaised,
            onSurfaceVariant = Muted,
            outline = Color(0xFF59657A),
            surfaceTint = Violet
        ),
        content = content
    )
}
