package com.avenlo.app.ui.components

import androidx.compose.animation.animateContentSize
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
 * Avenlo's reusable glass material.
 *
 * Haze supplies source-backed blur, refraction and lighting. A translucent
 * gradient remains as a graceful fallback when no source is provided.
 */
@Composable
fun GlassSurface(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val shape = RoundedCornerShape(26.dp)
    val hazeState = LocalAvenloHazeState.current
    val style = remember {
        GlassStyle.regular.then {
            tint(Color.White.copy(alpha = 0.12f))
            shape(shape)
            specularIntensity(0.58f)
            ambientResponse(0.22f)
        }
    }
    val material = if (hazeState != null) {
        Modifier.hazeGlass(input = HazeInput.Sources(hazeState), style = style)
    } else {
        Modifier
            .clip(shape)
            .background(
                Brush.linearGradient(
                    0f to Color(0x35FFFFFF),
                    0.22f to Color(0x20B8A7FF),
                    0.58f to Color(0x141C2638),
                    1f to Color(0x1AFFFFFF)
                )
            )
            .border(
                1.dp,
                Brush.linearGradient(
                    0f to Color(0x72FFFFFF),
                    0.38f to Color(0x25D9D0FF),
                    1f to Color(0x20FFFFFF)
                ),
                shape
            )
    }
    Box(
        modifier.animateContentSize().shadow(24.dp, shape, clip = false)
            .then(material)
    ) {
        Box(
            Modifier.align(Alignment.TopCenter).fillMaxWidth().height(1.dp)
                .background(Brush.horizontalGradient(listOf(Color.Transparent, Color(0x88FFFFFF), Color(0x20B8A7FF), Color.Transparent)))
        )
        content()
    }
}
