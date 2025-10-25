package com.nemanjapluzarev.presentation.editor.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nemanjapluzarev.domain.model.OutputType
import com.nemanjapluzarev.domain.model.ScriptOutput
import com.nemanjapluzarev.presentation.editor.util.highlightKotlin

@Composable
fun EditorPanelScreen(
    code: String,
    onCodeChange: (String) -> Unit,
    outputLines: List<ScriptOutput>,
    modifier: Modifier = Modifier
) {
    var text by remember { mutableStateOf(code) }
    val scrollState = rememberScrollState()
    val focusRequester = remember { FocusRequester() }
    var lineCount by remember { mutableStateOf(text.lines().size) }
    var lastScrolledLineCount by remember { mutableStateOf(lineCount) }
    val errorLines = outputLines.filter { it.type is OutputType.Error }
        .mapNotNull { (it.type as? OutputType.Error)?.line }

    LaunchedEffect(lineCount) {
        if (lineCount > lastScrolledLineCount) {
            scrollState.animateScrollTo(scrollState.maxValue)
            lastScrolledLineCount = lineCount
        }
    }

    Row(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF2B2B2B))
            .padding(4.dp)
    ) {
        Column(
            modifier = Modifier
                .width(50.dp)
                .fillMaxHeight()
                .background(Color(0xFF313335))
                .verticalScroll(scrollState)
                .padding(top = 4.dp),
            verticalArrangement = Arrangement.Top
        ) {
            val lines = text.lines().size
            for (i in 1..lines) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$i",
                        color = if (i in errorLines) Color(0xFFFFCDD2) else Color(0xFF858585),
                        fontSize = 12.sp,
                        lineHeight = 20.sp,
                        modifier = Modifier.padding(start = 6.dp)
                    )

                    if (i in errorLines) {
                        Box(
                            modifier = Modifier
                                .padding(top = 4.dp)
                                .size(8.dp)
                                .background(
                                    Color(0xFFF44336),
                                    shape = androidx.compose.foundation.shape.CircleShape
                                )
                        )
                    } else {
                        Spacer(modifier = Modifier.size(8.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.width(6.dp))

        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures { _ ->
                        focusRequester.requestFocus()
                    }
                }
                .verticalScroll(scrollState)
                .padding(top = 6.dp)
        ) {
            if (errorLines.isNotEmpty()) {
                ErrorBadge(
                    modifier = Modifier.align(Alignment.TopEnd),
                    errorCount = errorLines.size
                )
            }

            BasicTextField(
                modifier = Modifier.fillMaxSize()
                    .focusRequester(focusRequester),
                value = text,
                onValueChange = { newText ->
                    text = newText
                    onCodeChange(newText)
                    lineCount = newText.lines().size
                },
                textStyle = TextStyle(
                    color = Color(0xFFCCCCCC),
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    fontFamily = FontFamily.Monospace
                ),
                cursorBrush = SolidColor(Color(0xFFCC7832)),
                visualTransformation = {
                    TransformedText(
                        text = text.highlightKotlin(),
                        offsetMapping = OffsetMapping.Identity
                    )
                }
            )
        }
    }
}

@Composable
private fun ErrorBadge(
    modifier: Modifier = Modifier,
    errorCount: Int
) {
    if (errorCount <= 0) return
    Row(
        modifier = modifier
            .padding(end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Icon(
            modifier = Modifier.size(16.dp),
            tint = Color(0xFFF44336),
            imageVector = Icons.Outlined.ErrorOutline, contentDescription = "Error"
        )
        Text(
            text = errorCount.toString(),
            color = Color.White,
            fontSize = 12.sp
        )
    }
}
