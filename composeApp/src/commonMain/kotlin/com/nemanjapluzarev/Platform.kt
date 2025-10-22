package com.nemanjapluzarev

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform