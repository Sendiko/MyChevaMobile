package org.chevalierlab.my.core.util

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform