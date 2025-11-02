package org.chevalierlab.my.announcement.core.domain.models

data class Announcement(
    val id: Int,
    val profileUrl: String,
    val username: String,
    val timeStamp: String,
    val title: String,
    val content: String,
    val isBookmarked: Boolean = false,
    val imageUrl: String = "",
)
