package org.chevalierlab.my.core.network.utils

import org.chevalierlab.my.BASE_URL

fun resolveStorageUrl(path: String?): String {
    if (path.isNullOrBlank()) return ""
    val normalized = path.trim()
    if (normalized.startsWith("https://")) return normalized
    if (normalized.startsWith("http://")) return normalized.replaceFirst("http://", "https://")

    val origin = BASE_URL
        .trimEnd('/')
        .removeSuffix("/api")
        .trimEnd('/')
        .ifBlank { "https://my-chevalier.sendiko.dev" }

    return if (normalized.startsWith("/")) {
        "$origin$normalized"
    } else {
        "$origin/$normalized"
    }
}
