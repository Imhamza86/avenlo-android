package com.avenlo.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun GlassSurface(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val shape = RoundedCornerShape(26.dp)
    Box(modifier.clip(shape)
        .background(Brush.linearGradient(listOf(Color(0x2EFFFFFF), Color(0x16AFA1FF), Color(0x0DFFFFFF))))
        .border(1.dp, Brush.linearGradient(listOf(Color(0x55FFFFFF), Color(0x12FFFFFF))), shape),
        content = content)
}