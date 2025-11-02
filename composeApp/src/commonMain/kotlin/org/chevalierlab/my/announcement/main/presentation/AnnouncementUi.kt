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

    fun toDomain(): org.chevalierlab.my.announcement.main.domain.models.Announcement {
        return _root_ide_package_.org.chevalierlab.my.announcement.main.domain.models.Announcement(
            id = id.toInt(),
            profileUrl = profileUrl,
            username = username,
            timeStamp = time,
            title = time,
            content = content,
            isBookmarked = isBookmarked,
            imageUrl = imageUrl ?: ""
        )
    }
    companion object {
        fun fromDomain(announcement: org.chevalierlab.my.announcement.main.domain.models.Announcement): org.chevalierlab.my.announcement.main.presentation.AnnouncementUi {
            return _root_ide_package_.org.chevalierlab.my.announcement.main.presentation.AnnouncementUi(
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
