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

val LocalAvenloHazeState = staticCompositionLocalOf<HazeState?> { null }

/** Glass is reserved for spatial emphasis, not used as a default task container. */
enum class GlassMaterial { Focused, Control }

@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    material: GlassMaterial = GlassMaterial.Focused,
    content: @Composable BoxScope.() -> Unit
) {
    val hazeState = LocalAvenloHazeState.current
    val shape = when (material) {
        GlassMaterial.Focused -> RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
        GlassMaterial.Control -> RoundedCornerShape(26.dp)
    }
    val tint = when (material) {
        GlassMaterial.Focused -> Color(0xFFC3B4FF).copy(alpha = 0.085f)
        GlassMaterial.Control -> Color(0xFF9CE6DE).copy(alpha = 0.045f)
    }
    val elevation = if (material == GlassMaterial.Focused) 28.dp else 14.dp
    val style = remember(material) {
        (if (material == GlassMaterial.Focused) GlassStyle.regular else GlassStyle.clear).then {
            tint(tint)
            shape(shape)
            lightPosition(if (material == GlassMaterial.Focused) Alignment.TopStart else Alignment.TopCenter)
            specularIntensity(if (material == GlassMaterial.Focused) 0.52f else 0.30f)
            ambientResponse(if (material == GlassMaterial.Focused) 0.20f else 0.11f)
        }
    }
    val renderedMaterial = if (hazeState != null) {
        Modifier.hazeGlass(input = HazeInput.Sources(hazeState), style = style)
    } else {
        Modifier
            .clip(shape)
            .background(
                Brush.linearGradient(
                    0f to Color(0xFF25283A).copy(alpha = 0.98f),
                    0.42f to Color(0xFF1B2232).copy(alpha = 0.97f),
                    1f to Color(0xFF111827).copy(alpha = 0.99f)
                )
            )
            .border(1.dp, Color.White.copy(alpha = 0.13f), shape)
    }

    Box(modifier.shadow(elevation, shape, clip = false).then(renderedMaterial)) {
        Box(
            Modifier.align(Alignment.TopCenter).fillMaxWidth().height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            Color.White.copy(alpha = if (material == GlassMaterial.Focused) 0.42f else 0.24f),
                            Color(0xFF9CE6DE).copy(alpha = 0.18f),
                            Color.Transparent
                        )
                    )
                )
        )
        content()
    }
}
