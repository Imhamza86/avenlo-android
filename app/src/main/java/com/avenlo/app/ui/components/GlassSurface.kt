package com.avenlo.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Avenlo's layered surface primitive.
 *
 * Compose's standard blur modifier blurs the composable's own content, not the
 * pixels behind it. This component uses translucent material, specular edge
 * lighting and depth instead of claiming a false backdrop blur.
 */
@Composable
fun GlassSurface(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val shape = RoundedCornerShape(26.dp)
    Box(
        modifier
            .shadow(24.dp, shape, clip = false, ambientColor = Color(0x55000000), spotColor = Color(0x66000000))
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
    ) {
        Box(
            Modifier.align(Alignment.TopCenter).fillMaxWidth().height(1.dp)
                .background(Brush.horizontalGradient(listOf(Color.Transparent, Color(0x88FFFFFF), Color(0x20B8A7FF), Color.Transparent)))
        )
        content()
    }
}
