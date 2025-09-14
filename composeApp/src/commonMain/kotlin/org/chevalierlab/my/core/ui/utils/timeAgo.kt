package org.chevalierlab.my.core.ui.utils

import kotlin.time.Clock
import kotlin.time.Duration
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
fun timeAgo(timestamp: String): String {
    val dateTime: Instant = Instant.parse(timestamp)
    val now: kotlin.time.Instant = Clock.System.now()
    val duration: Duration = now - dateTime

    return when {
        duration.inWholeMinutes < 1 -> "just now"
        duration.inWholeMinutes < 60 -> "${duration.inWholeMinutes} minutes ago"
        duration.inWholeHours < 24 -> "${duration.inWholeHours} hours ago"
        duration.inWholeDays < 7 -> "${duration.inWholeDays} days ago"
        duration.inWholeDays < 30 -> "${duration.inWholeDays / 7} weeks ago"
        duration.inWholeDays < 365 -> "${duration.inWholeDays / 30} months ago"
        else -> "${duration.inWholeDays / 365} years ago"
    }
}