package com.nemanjapluzarev

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nemanjapluzarev.domain.model.ScriptOutput
import com.nemanjapluzarev.domain.repository.ScriptRunnerRepository
import com.nemanjapluzarev.domain.repository.createScriptRunner
import com.nemanjapluzarev.presentation.core.component.ResizableHorizontalPanels
import com.nemanjapluzarev.presentation.core.component.Toolbar
import com.nemanjapluzarev.presentation.editor.screen.EditorPanelScreen
import com.nemanjapluzarev.presentation.output.screen.OutputPanelScreen
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun ScriptRunnerApp() {
    val scriptRunnerRepository: ScriptRunnerRepository = remember { createScriptRunner() }
    val isRunning by scriptRunnerRepository.isRunning.collectAsStateWithLifecycle()
    val exitCode by scriptRunnerRepository.exitCode.collectAsStateWithLifecycle()

    var code by remember { mutableStateOf("") }
    var outputLines by remember { mutableStateOf<List<ScriptOutput>>(emptyList()) }
    val scope = rememberCoroutineScope()

    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Toolbar(
                isRunning = isRunning,
                exitCode = exitCode,
                onRun = {
                    outputLines = emptyList()
                    scope.launch {
                        scriptRunnerRepository.runScript(code).collect { output ->
                            outputLines = outputLines + ScriptOutput(
                                text = output.text,
                                type = output.type
                            )
                        }
                    }
                },
                onStop = scriptRunnerRepository::stop,
                onRerun = {
                    outputLines = emptyList()
                    scope.launch {
                        scriptRunnerRepository.runScript(code).collect { output ->
                            outputLines = outputLines + ScriptOutput(
                                text = output.text,
                                type = output.type
                            )
                        }
                    }
                }
            )
            Divider(
                modifier = Modifier
                    .background(Color(0xFF4C5052))
            )
            ResizableHorizontalPanels(
                modifier = Modifier.fillMaxSize(),
                left = {
                    EditorPanelScreen(
                        code = code,
                        onCodeChange = { code = it }
                    )
                },
                right = {
                    OutputPanelScreen(outputLines = outputLines)
                }
            )
        }
    }
}