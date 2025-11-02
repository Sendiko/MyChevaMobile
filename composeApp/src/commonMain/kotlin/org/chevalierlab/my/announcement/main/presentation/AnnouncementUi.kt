package org.chevalierlab.my.announcement.main.presentation

import org.chevalierlab.my.announcement.main.domain.models.Announcement

data class AnnouncementUi(
    val id: String,
    val profileUrl: String,
    val username: String,
    val time: String,
    val title: String,
    val content: String,
    val isBookmarked: Boolean = false,
    val imageUrl: String? = null,
) {

    fun toDomain(): Announcement {
        return Announcement(
            id = id.toInt(),
            profileUrl = profileUrl,
            username = username,
            timeStamp = time,
            title = title,
            content = content,
            isBookmarked = isBookmarked,
            imageUrl = imageUrl ?: ""
        )
    }
    companion object {
        fun fromDomain(announcement: Announcement): AnnouncementUi {
            return AnnouncementUi(
                id = announcement.id.toString(),
                profileUrl = announcement.profileUrl,
                username = announcement.username,
                time = announcement.timeStamp,
                content = announcement.content,
                title = announcement.title,
                isBookmarked = announcement.isBookmarked,
                imageUrl = announcement.imageUrl
            )
        }
    }
}
