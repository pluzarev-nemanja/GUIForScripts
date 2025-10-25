package com.nemanjapluzarev.data.parser

import com.nemanjapluzarev.domain.model.OutputType
import com.nemanjapluzarev.domain.parser.ScriptErrorParser
import com.nemanjapluzarev.domain.util.ScriptErrorPatterns

class ScriptErrorParserImpl : ScriptErrorParser {

    override fun parse(line: String): OutputType.Error {
        val match = ScriptErrorPatterns.KOTLIN_ERROR_REGEX.find(line)
        match?.destructured?.let { (lineNumber, column, message) ->
            return OutputType.Error(
                message = message.trim(),
                line = lineNumber.toInt(),
                column = column.toInt()
            )
        }
        return OutputType.Error(
            message = line,
            line = 0,
            column = 0
        )
    }
}