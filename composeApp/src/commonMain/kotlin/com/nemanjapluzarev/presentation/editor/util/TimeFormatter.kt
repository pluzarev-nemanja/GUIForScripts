package com.nemanjapluzarev.presentation.editor.util

import kotlinx.datetime.*
import kotlinx.datetime.format.char
import kotlin.time.ExperimentalTime

object TimeFormatter {
    @OptIn(ExperimentalTime::class)
    fun formatTimestamp(millis: Long): String {
        val instant = Instant.fromEpochMilliseconds(millis)
        val local = instant.toLocalDateTime(TimeZone.currentSystemDefault())
        val timeFormat = LocalDateTime.Format {
            hour()
            char(':')
            minute()
            char(':')
            second()
        }
        return local.format(timeFormat)
    }
}