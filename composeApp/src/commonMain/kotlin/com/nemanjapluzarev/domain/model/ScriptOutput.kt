package com.nemanjapluzarev.domain.model

import kotlin.time.Clock
import kotlin.time.ExperimentalTime

data class ScriptOutput @OptIn(ExperimentalTime::class) constructor(
    val text: String,
    val type: OutputType,
    val timestamp: Long = Clock.System.now().toEpochMilliseconds()
)