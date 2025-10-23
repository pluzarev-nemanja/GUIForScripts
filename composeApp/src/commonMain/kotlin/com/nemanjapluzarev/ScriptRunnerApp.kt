package com.nemanjapluzarev

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.nemanjapluzarev.presentation.core.component.ResizableHorizontalPanels
import com.nemanjapluzarev.presentation.core.component.Toolbar
import com.nemanjapluzarev.presentation.editor.screen.EditorPanelScreen
import com.nemanjapluzarev.presentation.output.screen.OutputLine
import com.nemanjapluzarev.presentation.output.screen.OutputPanelScreen
import com.nemanjapluzarev.presentation.output.screen.OutputType
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun ScriptRunnerApp() {
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Toolbar(
                isRunning = false,
                exitCode = null,
                onRun = { },
                onStop = { },
                onRerun = { }
            )
            ResizableHorizontalPanels(
                modifier = Modifier.fillMaxSize(),
                left = {
                    EditorPanelScreen(
                        code = "code",
                        onCodeChange = { }
                    )
                },
                right = {
                    OutputPanelScreen(
                        outputLines = listOf(
                            OutputLine("Running script...", OutputType.NORMAL),
                            OutputLine("Error: cannot find foo", OutputType.ERROR),
                            OutputLine("Warning: unused variable", OutputType.WARNING)
                        )
                    )
                }
            )
        }
    }
}