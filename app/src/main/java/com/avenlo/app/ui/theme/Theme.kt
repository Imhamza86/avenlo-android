package com.avenlo.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Avenlo's visual identity: mineral graphite, soft mineral light and restrained jade.
val Ink = Color(0xFF0B1011)
val Mist = Color(0xFFE8EBE4)
val Muted = Color(0xFFA2ACA7)
val Quiet = Color(0xFF71807A)
val Accent = Color(0xFFA8C9B8)
val AccentSoft = Color(0xFFB7A9CE)
val GlassBase = Color(0xFF151D1C)
val GlassRaised = Color(0xFF202A27)
val Hairline = Color(0x26E8EBE4)

@Composable
fun AvenloTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            onPrimary = Ink,
            secondary = AccentSoft,
            onSecondary = Ink,
            background = Ink,
            onBackground = Mist,
            surface = GlassBase,
            onSurface = Mist,
            surfaceVariant = GlassRaised,
            onSurfaceVariant = Muted,
            outline = Color(0xFF52615A),
            surfaceTint = Accent
        ),
        content = content
    )
}
