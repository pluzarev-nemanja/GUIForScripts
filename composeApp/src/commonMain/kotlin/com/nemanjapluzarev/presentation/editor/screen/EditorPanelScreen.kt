package com.nemanjapluzarev.presentation.editor.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

    Row(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF2B2B2B))
            .padding(4.dp)
    ) {
        Column(
            modifier = Modifier
                .width(40.dp)
                .fillMaxHeight()
                .background(Color(0xFF313335))
                .padding(top = 4.dp),
            verticalArrangement = Arrangement.Top
        ) {
            val lines = text.lines().size
            for (i in 1..lines) {
                Text(
                    text = "$i",
                    color = Color(0xFF858585),
                    fontSize = 12.sp,
                    lineHeight = 20.sp,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(4.dp))
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 4.dp)
                .verticalScroll(scrollState)
        ) {
            BasicTextField(
                modifier = Modifier.fillMaxSize(),
                value = text,
                onValueChange = {
                    text = it
                    onCodeChange(it)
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