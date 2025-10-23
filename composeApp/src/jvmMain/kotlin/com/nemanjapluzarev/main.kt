package com.nemanjapluzarev

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import java.awt.Dimension

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Compose Script Runner",
        state = rememberWindowState(
            width = 800.dp,
            height = 600.dp
        )
    ) {
        window.minimumSize = Dimension(600, 400)
        ScriptRunnerApp()
    }
}