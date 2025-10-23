package com.nemanjapluzarev.presentation.output.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nemanjapluzarev.domain.model.OutputType
import com.nemanjapluzarev.domain.model.ScriptOutput
import com.nemanjapluzarev.presentation.core.component.SmallIconButton
import com.nemanjapluzarev.presentation.editor.util.TimeFormatter.formatTimestamp
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun OutputPanelScreen(
    modifier: Modifier = Modifier,
    onClear: () -> Unit,
    outputLines: List<ScriptOutput> = emptyList()
) {
    val listState = rememberLazyListState()
    var query by remember { mutableStateOf("") }
    val filtered = remember(outputLines, query) {
        if (query.isBlank()) outputLines else outputLines.filter {
            it.text.contains(
                query,
                ignoreCase = true
            )
        }
    }
    val buttonBg = Color(0xFF3C3F41)
    val iconColor = Color(0xFFAEB1B3)

    LaunchedEffect(filtered.size) {
        if (filtered.isNotEmpty()) {
            listState.animateScrollToItem(filtered.size - 1)
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color(0xFF212121)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 10.dp)
                        .background(Color(0xFF313131), RoundedCornerShape(6.dp))
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color(0xFF9E9E9E),
                        modifier = Modifier.padding(end = 8.dp)
                    )

                    Box(modifier = Modifier.weight(1f)) {
                        BasicTextField(
                            value = query,
                            onValueChange = { query = it },
                            singleLine = true,
                            cursorBrush = SolidColor(Color(0xFFCC7832)),
                            textStyle = androidx.compose.ui.text.TextStyle(
                                color = Color(0xFFEEEEEE),
                                fontFamily = FontFamily.Monospace,
                                fontSize = 13.sp
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            decorationBox = { inner ->
                                if (query.isEmpty()) {
                                    Text(
                                        "Filter logs...",
                                        color = Color(0xFF9E9E9E),
                                        fontSize = 13.sp,
                                        fontFamily = FontFamily.Monospace
                                    )
                                }
                                inner()
                            }
                        )
                    }
                    IconButton(
                        modifier = Modifier.size(18.dp),
                        onClick = { query = "" }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear filter",
                            tint = Color(0xFF9E9E9E)
                        )
                    }
                }
                SmallIconButton(
                    onClick = onClear,
                    backgroundColor = buttonBg,
                    iconTint = iconColor
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Clear Console",
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF232323))
                    .padding(horizontal = 8.dp, vertical = 6.dp)
            ) {
                Text(
                    "Time",
                    color = Color(0xFF9E9E9E),
                    fontSize = 12.sp,
                    modifier = Modifier.width(92.dp)
                )
                Text(
                    "Level",
                    color = Color(0xFF9E9E9E),
                    fontSize = 12.sp,
                    modifier = Modifier.width(48.dp)
                )
                Text("Message", color = Color(0xFF9E9E9E), fontSize = 12.sp)
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF1E1E1E))
            ) {
                itemsIndexed(filtered) { index, line ->
                    val tsText = remember(line.timestamp) {
                        formatTimestamp(line.timestamp)
                    }
                    LogcatRow(
                        timestamp = tsText,
                        output = line,
                        index = index
                    )
                }
            }
        }
    }
}

@Composable
private fun LogcatRow(timestamp: String, output: ScriptOutput, index: Int) {
    val (badgeChar, badgeColor) = when (output.type) {
        OutputType.StdErr -> "E" to Color(0xFFF44336)
        OutputType.Info -> "D" to Color(0xFF64B5F6)
        OutputType.StdOut -> "I" to Color(0xFF8BC34A)
    }

    val bg by animateColorAsState(
        targetValue = if (index % 2 == 0) Color(0xFF1E1E1E) else Color(
            0xFF1A1A1A
        )
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = timestamp,
            color = Color(0xFF9E9E9E),
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            modifier = Modifier.width(92.dp)
        )
        Box(
            modifier = Modifier
                .width(40.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(badgeColor)
                .padding(vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = badgeChar,
                color = Color.Black,
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        SelectionContainer {
            val annotated = buildAnnotatedString {
                val text = output.text
                val colonIdx = text.indexOf(": ")
                if (colonIdx > 0) {
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF9E9E9E),
                            fontFamily = FontFamily.Monospace
                        )
                    ) {
                        append(text.substring(0, colonIdx + 1))
                        append(" ")
                    }
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFFEEEEEE),
                            fontFamily = FontFamily.Monospace
                        )
                    ) {
                        append(text.substring(colonIdx + 2))
                    }
                } else {
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFFEEEEEE),
                            fontFamily = FontFamily.Monospace
                        )
                    ) {
                        append(text)
                    }
                }
            }

            Text(
                text = annotated,
                fontFamily = FontFamily.Monospace,
                fontSize = 13.sp,
                maxLines = Int.MAX_VALUE,
                overflow = TextOverflow.Clip,
                modifier = Modifier.weight(1f)
            )
        }
    }
}