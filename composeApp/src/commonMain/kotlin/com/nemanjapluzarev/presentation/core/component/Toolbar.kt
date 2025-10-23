package com.nemanjapluzarev.presentation.core.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Toolbar(
    modifier: Modifier = Modifier,
    isRunning: Boolean,
    exitCode: Int?,
    onRun: () -> Unit,
    onStop: () -> Unit,
    onRerun: () -> Unit,
    compactIconSize: Dp = 18.dp
) {
    val surface = MaterialTheme.colorScheme.surface
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp)
            .background(surface)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            SmallIconButton(
                onClick = onRun,
                enabled = !isRunning,
                tooltip = "Run (Shift+F10)",
                content = {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Run",
                        modifier = Modifier.size(compactIconSize)
                    )
                }
            )

            Spacer(Modifier.width(6.dp))

            SmallIconButton(
                onClick = onStop,
                enabled = isRunning,
                tooltip = "Stop",
                content = {
                    Icon(
                        imageVector = Icons.Default.Stop,
                        contentDescription = "Stop",
                        modifier = Modifier.size(compactIconSize)
                    )
                }
            )

            Spacer(Modifier.width(6.dp))

            SmallIconButton(
                onClick = onRerun,
                enabled = !isRunning,
                tooltip = "Rerun",
                content = {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Rerun",
                        modifier = Modifier.size(compactIconSize)
                    )
                }
            )

            Spacer(Modifier.width(10.dp))

            Divider(
                modifier = Modifier
                    .width(1.dp)
                    .height(28.dp)
                    .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
            )
        }

        Spacer(Modifier.width(12.dp))

        val statusColor by animateColorAsState(
            targetValue = if (isRunning) Color(0xFFF2C94C) else Color(
                0xFF4CAF50
            )
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 8.dp, vertical = 6.dp)
        ) {
            // small dot
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(statusColor)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = if (isRunning) "Running" else "Idle",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(Modifier.weight(1f))

        exitCode?.let { code ->
            val bg = if (code == 0) Color(0xFF2E7D32) else Color(0xFFB71C1C)
            val text = "Exit: $code"

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(bg)
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(text = text, color = Color.White, fontSize = 13.sp)
            }
        }

        Spacer(Modifier.width(8.dp))

        SmallIconButton(
            onClick = {}, enabled = true, tooltip = "Diagnostics"
        ) {
            Icon(
                imageVector = Icons.Default.BugReport,
                contentDescription = "Diagnostics",
                modifier = Modifier.size(compactIconSize)
            )
        }
    }
}

@Composable
private fun SmallIconButton(
    onClick: () -> Unit,
    enabled: Boolean = true,
    tooltip: String? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val base = MaterialTheme.colorScheme.surfaceVariant
    val bg = if (enabled) base else base.copy(alpha = 0.6f)

    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(bg)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f),
                shape = RoundedCornerShape(6.dp)
            )
            .clickable(enabled = enabled, onClick = onClick)
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface) {
            content()
        }
    }
}