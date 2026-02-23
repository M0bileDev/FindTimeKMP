package com.example.findtimekmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform