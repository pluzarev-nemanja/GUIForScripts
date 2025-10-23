package com.nemanjapluzarev.domain.repository

import com.nemanjapluzarev.domain.model.ScriptOutput
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface ScriptRunnerRepository {
    val isRunning: StateFlow<Boolean>
    val exitCode: StateFlow<Int?>
    fun runScript(code: String): Flow<ScriptOutput>
    fun stop()
}
expect fun createScriptRunner(): ScriptRunnerRepository