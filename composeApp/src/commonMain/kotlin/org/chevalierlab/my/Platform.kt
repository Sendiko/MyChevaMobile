package org.chevalierlab.my

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform