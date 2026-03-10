package com.bks.terminal

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
