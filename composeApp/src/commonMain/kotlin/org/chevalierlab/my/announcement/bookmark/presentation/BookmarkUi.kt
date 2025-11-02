package org.chevalierlab.my.announcement.bookmark.presentation

import org.chevalierlab.my.announcement.main.domain.models.Announcement

data class BookmarkUi(
    val id: String,
    val profileUrl: String,
    val username: String,
    val time: String,
    val title: String,
    val content: String,
) {

    fun toAnnouncement(): Announcement {
        return Announcement(
            id = id.toInt(),
            profileUrl = profileUrl,
            username = username,
            timeStamp = time,
            title = title,
            content = content
        )
    }

    companion object {
        fun fromAnnouncement(announcement: Announcement): BookmarkUi {
            return BookmarkUi(
                id = announcement.id.toString(),
                profileUrl = announcement.profileUrl,
                username = announcement.username,
                time = announcement.timeStamp,
                title = announcement.title,
                content = announcement.content
            )
        }
    }
}
