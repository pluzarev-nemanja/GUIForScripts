package com.nemanjapluzarev.data.parser

import com.nemanjapluzarev.domain.model.OutputType
import com.nemanjapluzarev.domain.parser.ScriptErrorParser
import com.nemanjapluzarev.domain.util.ScriptErrorPatterns

class ScriptErrorParserImpl : ScriptErrorParser {

    override fun parse(line: String): OutputType.Error? =
        ScriptErrorPatterns.KOTLIN_ERROR_REGEX.find(line)?.destructured?.let { (lineNumber, column, message) ->
            return OutputType.Error(
                message = message.trim(),
                line = lineNumber.toInt(),
                column = column.toInt()
            )
        }
}