package com.nemanjapluzarev.domain.parser

import com.nemanjapluzarev.domain.model.OutputType

interface ScriptErrorParser {
    fun parse(line: String): OutputType.Error?
}