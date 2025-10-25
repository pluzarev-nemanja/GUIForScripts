package com.nemanjapluzarev.domain.repository

import com.nemanjapluzarev.data.parser.ScriptErrorParserImpl
import com.nemanjapluzarev.domain.model.OutputType
import com.nemanjapluzarev.domain.model.ScriptOutput
import com.nemanjapluzarev.domain.parser.ScriptErrorParser
import com.nemanjapluzarev.domain.util.ScriptParams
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

actual fun createScriptRunner(): ScriptRunnerRepository =
    DesktopScriptRunnerRepository(scriptErrorParser = ScriptErrorParserImpl())

class DesktopScriptRunnerRepository(
    private val scriptErrorParser: ScriptErrorParser
) : ScriptRunnerRepository {
    private val mutableIsRunning = MutableStateFlow(false)
    override val isRunning: StateFlow<Boolean> = mutableIsRunning

    private val mutableExitCode = MutableStateFlow<Int?>(null)
    override val exitCode: StateFlow<Int?> = mutableExitCode

    private var process: Process? = null
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun runScript(code: String): Flow<ScriptOutput> = channelFlow {
        val tempFile = File.createTempFile(ScriptParams.SCRIPT_NAME, ScriptParams.SCRIPT_EXTENSION)
            .apply { writeText(code) }

        val pb = ProcessBuilder("kotlinc", "-script", tempFile.absolutePath)
        process = pb.start()

        mutableIsRunning.value = true
        mutableExitCode.value = null

        val outJob = scope.launch {
            process?.inputStream?.bufferedReader()?.useLines { lines ->
                lines.forEach { line -> trySend(ScriptOutput(type = OutputType.Standard(line))) }
            }
        }

        val errJob = scope.launch {
            process?.errorStream?.bufferedReader()?.useLines { lines ->
                lines.forEach { line -> trySend(ScriptOutput(type = scriptErrorParser.parse(line))) }
            }
        }

        val exitCode = process?.waitFor() ?: -1
        outJob.join()
        errJob.join()

        mutableExitCode.value = exitCode
        mutableIsRunning.value = false

        trySend(ScriptOutput(type = OutputType.Info("Process exited with code $exitCode")))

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