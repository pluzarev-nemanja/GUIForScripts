package com.nemanjapluzarev.domain.repository

import com.nemanjapluzarev.domain.model.ScriptOutput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import java.io.File
import com.nemanjapluzarev.domain.model.OutputType

actual fun createScriptRunner(): ScriptRunnerRepository = DesktopScriptRunnerRepository()
class DesktopScriptRunnerRepository : ScriptRunnerRepository {
    private val mutableIsRunning = MutableStateFlow(false)
    override val isRunning: StateFlow<Boolean> = mutableIsRunning

    private val mutableExitCode = MutableStateFlow<Int?>(null)
    override val exitCode: StateFlow<Int?> = mutableExitCode

    private var process: Process? = null
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun runScript(code: String): Flow<ScriptOutput> = channelFlow {
        val tempFile = File.createTempFile("foo", ".kts").apply { writeText(code) }

        val pb = ProcessBuilder("kotlinc", "-script", tempFile.absolutePath)
        process = pb.start()

        mutableIsRunning.value = true
        mutableExitCode.value = null

        val outJob = scope.launch {
            process?.inputStream?.bufferedReader()?.useLines { lines ->
                lines.forEach { line -> trySend(ScriptOutput(line, OutputType.StdOut)) }
            }
        }

        val errJob = scope.launch {
            process?.errorStream?.bufferedReader()?.useLines { lines ->
                lines.forEach { line -> trySend(ScriptOutput(line, OutputType.StdErr)) }
            }
        }

        val exitCode = process?.waitFor() ?: -1
        outJob.join()
        errJob.join()

        mutableExitCode.value = exitCode
        mutableIsRunning.value = false

        trySend(ScriptOutput("Process exited with code $exitCode", OutputType.Info))

        awaitClose {
            process?.destroy()
            process = null
        }
    }.flowOn(Dispatchers.IO)

    override fun stop() {
        process?.destroy()
        process = null
        mutableIsRunning.value = false
    }
}