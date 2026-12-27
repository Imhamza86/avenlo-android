package com.avenlo.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass

/** Shared backdrop source for Avenlo's foreground glass materials. */
val LocalAvenloHazeState = staticCompositionLocalOf<HazeState?> { null }

/**
 * Distinct optical roles in Avenlo's material hierarchy.
 * Text-heavy surfaces use a deeper regular material; task rows stay quieter;
 * the editor receives the strongest tint and edge response for legibility.
 */
enum class GlassMaterial {
    Primary,
    Secondary,
    Editor
}

/**
 * Reusable source-backed glass. The Haze source supplies backdrop sampling,
 * blur and refraction; per-role tint, specular response and elevation establish
 * depth without making every surface equally bright or heavy.
 */
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    material: GlassMaterial = GlassMaterial.Primary,
    content: @Composable BoxScope.() -> Unit
) {
    val hazeState = LocalAvenloHazeState.current
    val shape = when (material) {
        GlassMaterial.Primary -> RoundedCornerShape(26.dp)
        GlassMaterial.Secondary -> RoundedCornerShape(22.dp)
        GlassMaterial.Editor -> RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp, bottomStart = 24.dp, bottomEnd = 24.dp)
    }
    val tintColor = when (material) {
        GlassMaterial.Primary -> Color.White.copy(alpha = 0.105f)
        GlassMaterial.Secondary -> Color(0xFFB9C7E8).copy(alpha = 0.075f)
        GlassMaterial.Editor -> Color(0xFFB9A9FF).copy(alpha = 0.17f)
    }
    val elevation = when (material) {
        GlassMaterial.Primary -> 20.dp
        GlassMaterial.Secondary -> 10.dp
        GlassMaterial.Editor -> 30.dp
    }
    val baseStyle = if (material == GlassMaterial.Secondary) GlassStyle.clear else GlassStyle.regular
    val style = remember(material, shape) {
        baseStyle.then {
            tint(tintColor)
            shape(shape)
            lightPosition(
                when (material) {
                    GlassMaterial.Primary -> Alignment.CenterStart
                    GlassMaterial.Secondary -> Alignment.TopCenter
                    GlassMaterial.Editor -> Alignment.TopStart
                }
            )
            specularIntensity(
                when (material) {
                    GlassMaterial.Primary -> 0.58f
                    GlassMaterial.Secondary -> 0.38f
                    GlassMaterial.Editor -> 0.72f
                }
            )
            ambientResponse(
                when (material) {
                    GlassMaterial.Primary -> 0.22f
                    GlassMaterial.Secondary -> 0.14f
                    GlassMaterial.Editor -> 0.28f
                }
            )
        }
    }
    val materialModifier = if (hazeState != null) {
        Modifier.hazeGlass(input = HazeInput.Sources(hazeState), style = style)
    } else {
        Modifier
            .clip(shape)
            .background(
                Brush.linearGradient(
                    0f to tintColor.copy(alpha = 0.95f),
                    0.28f to Color(0xFF8D80C7).copy(alpha = 0.12f),
                    0.62f to Color(0xFF1C2638).copy(alpha = 0.76f),
                    1f to Color.White.copy(alpha = 0.055f)
                )
            )
            .border(
                1.dp,
                Brush.linearGradient(
                    0f to Color.White.copy(alpha = 0.48f),
                    0.42f to Color(0xFFD9D0FF).copy(alpha = 0.16f),
                    1f to Color.White.copy(alpha = 0.12f)
                ),
                shape
            )
    }

    Box(
        modifier.shadow(elevation, shape, clip = false).then(materialModifier)
    ) {
        // A restrained top-edge glint gives the surface a readable boundary
        // without adding another blur pass or a continuously animated effect.
        Box(
            Modifier.align(Alignment.TopCenter).fillMaxWidth().height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            Color.White.copy(alpha = if (material == GlassMaterial.Secondary) 0.28f else 0.52f),
                            Color(0xFFB8A7FF).copy(alpha = 0.22f),
                            Color.Transparent
                        )
                    )
                )
        )
        content()
    }
}
