package com.lime.region_codes_kz.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit

@Composable
fun AutoScaledText(
    text: String,
    modifier: Modifier = Modifier,
    maxFontSize: TextUnit,
    textColor: Color = Color.Black,
    textAlign: TextAlign = TextAlign.Center,
    minScale: Float = 0.5f,
    shrinkStep: Float = 0.9f
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var needsShrink by remember { mutableStateOf(false) }

    LaunchedEffect(needsShrink) {
        if (needsShrink && scale > minScale) {
            scale = (scale * shrinkStep).coerceAtLeast(minScale)
            needsShrink = false
        }
    }

    Text(
        text = text,
        fontSize = maxFontSize,
        maxLines = 1,
        color = textColor,
        textAlign = textAlign,
        modifier = modifier.graphicsLayer {
            scaleX = scale
            scaleY = scale
        },
        onTextLayout = { layout ->
            if (layout.didOverflowWidth && scale > minScale) {
                needsShrink = true
            }
        }
    )
}