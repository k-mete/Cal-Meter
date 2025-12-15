package com.dimsen.calmeter

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform