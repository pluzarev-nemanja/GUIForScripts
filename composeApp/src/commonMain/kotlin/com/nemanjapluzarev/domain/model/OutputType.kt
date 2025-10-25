package com.nemanjapluzarev.domain.model

sealed class OutputType(val text: String) {
    data class Standard(val message: String) : OutputType(text = message)
    data class Error(val message: String, val line: Int, val column: Int) :
        OutputType(text = message)

    data class Info(val message: String) : OutputType(text = message)
}