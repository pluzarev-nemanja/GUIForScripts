package com.nemanjapluzarev.presentation.core.component

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nemanjapluzarev.presentation.core.extension.cursorForHorizontalResize

@Composable
fun ResizableHorizontalPanels(
    modifier: Modifier = Modifier,
    initialRatio: Float = 0.5f,
    dividerWidth: Dp = 2.dp,
    left: @Composable () -> Unit,
    right: @Composable () -> Unit
) {
    var ratio by remember { mutableStateOf(initialRatio) }

    BoxWithConstraints(modifier = modifier) {
        val maxWidthPx = constraints.maxWidth.toFloat()

        Row(Modifier.fillMaxSize()) {
            Box(
                Modifier
                    .fillMaxHeight()
                    .weight(ratio.toFloat())
            ) { left() }

            Box(
                Modifier
                    .width(dividerWidth)
                    .fillMaxHeight()
                    .cursorForHorizontalResize()
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            val deltaRatio = dragAmount.x / maxWidthPx
                            ratio = (ratio + deltaRatio).coerceIn(0.4f, 0.7f)
                        }
                    }
                    .background(Color(0xFF858585))
            )

            Box(
                Modifier
                    .fillMaxHeight()
                    .weight((1f - ratio))
            ) { right() }
        }
    }
}