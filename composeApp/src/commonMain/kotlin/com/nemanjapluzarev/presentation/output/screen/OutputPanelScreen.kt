package com.nemanjapluzarev.presentation.output.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OutputPanelScreen(
    modifier: Modifier = Modifier,
    outputLines: List<OutputLine> = emptyList()
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF2B2B2B))
            .padding(10.dp)
            .verticalScroll(scrollState)
    ) {
        val text = buildAnnotatedString {
            outputLines.forEach { line ->
                when (line.type) {
                    OutputType.NORMAL -> withStyle(style = SpanStyle(color = Color(0xFFCCCCCC))) {
                        append(line.text)
                    }
                    OutputType.ERROR -> withStyle(style = SpanStyle(color = Color(0xFFF44336))) {
                        append(line.text)
                    }
                    OutputType.WARNING -> withStyle(style = SpanStyle(color = Color(0xFFFFC107))) {
                        append(line.text)
                    }
                }
                append("\n")
            }
        }

        Text(
            text = text,
            fontFamily = FontFamily.Monospace,
            fontSize = 14.sp
        )
    }
}
data class OutputLine(val text: String, val type: OutputType)
enum class OutputType { NORMAL, ERROR, WARNING }
