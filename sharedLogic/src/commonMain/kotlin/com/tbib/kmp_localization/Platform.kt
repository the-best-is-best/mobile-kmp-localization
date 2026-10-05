package com.tbib.kmp_localization

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
