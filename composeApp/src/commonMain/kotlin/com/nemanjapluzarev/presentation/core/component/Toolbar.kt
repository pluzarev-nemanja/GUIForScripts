package com.nemanjapluzarev.presentation.core.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
    hasRunOnce: Boolean,
    exitCode: Int?,
    onRun: () -> Unit,
    onStop: () -> Unit,
    compactIconSize: Dp = 18.dp
) {

    val toolbarBg = Color(0xFF2B2B2B)
    val buttonBg = Color(0xFF3C3F41)
    val dividerColor = Color(0xFF4C5052)
    val iconColor = Color(0xFFAEB1B3)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp)
            .background(toolbarBg)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {

            SmallIconButton(
                onClick = { if (isRunning) onStop() else onRun() },
                enabled = true,
                backgroundColor = buttonBg,
                iconTint = iconColor
            ) {
                Icon(
                    imageVector = if (isRunning) Icons.Default.Stop else if (hasRunOnce) Icons.Default.Refresh else Icons.Default.PlayArrow,
                    contentDescription = if (isRunning) "Stop" else if (hasRunOnce) "Refresh" else "Run",
                    modifier = Modifier.size(compactIconSize)
                )
            }
            Spacer(Modifier.width(10.dp))

            Divider(
                modifier = Modifier
                    .width(1.dp)
                    .height(28.dp)
                    .background(dividerColor)
            )
        }

        Spacer(Modifier.width(12.dp))

        val statusColor by animateColorAsState(
            if (isRunning) Color(0xFFF2C94C) else Color(0xFF4CAF50)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(buttonBg)
                .padding(horizontal = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(statusColor)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = if (isRunning) "Running" else "Ready",
                fontSize = 13.sp,
                color = iconColor
            )
        }

        Spacer(Modifier.weight(1f))

        exitCode?.let { code ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (code == 0) Color(0xFF2E7D32) else Color(0xFFB71C1C))
                    .padding(horizontal = 8.dp)
            ) {
                Text(text = "Exit code: $code", color = Color.White, fontSize = 13.sp)
            }
        }
    }
}