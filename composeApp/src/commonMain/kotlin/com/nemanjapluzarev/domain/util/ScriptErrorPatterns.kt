package com.nemanjapluzarev.domain.util

object ScriptErrorPatterns {

    /**
     * Matches Kotlin compilation errors in format:
     * /path/file.kts:3:1: error: message...
     *
     * Groups:
     * 1 = line number
     * 2 = column number
     * 3 = error message
     */
    val KOTLIN_ERROR_REGEX: Regex = Regex(""".+:(\d+):(\d+): error: (.*)""")
}