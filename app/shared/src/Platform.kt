package com.example.template_kmp_ktc

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
