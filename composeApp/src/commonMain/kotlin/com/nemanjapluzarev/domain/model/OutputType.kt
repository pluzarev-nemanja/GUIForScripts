package com.nemanjapluzarev.domain.model

sealed class OutputType {
    object StdOut : OutputType()
    object StdErr : OutputType()
    object Info : OutputType()
}