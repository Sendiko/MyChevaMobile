package org.chevalierlab.my.announcement.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.announcement.core.domain.models.Announcement
import org.chevalierlab.my.core.network.utils.resolveStorageUrl

@Serializable
data class AnnouncementsItem(

    @SerialName("id")
    val id: Int,

    @SerialName("user_id")
    val userId: Int,

    @SerialName("title")
    val title: String,

    @SerialName("content")
    val content: String,

    @SerialName("image_url")
    val imageUrl: String? = null,

    @SerialName("author")
    val userItem: UserItem? = null,

    @SerialName("created_at")
    val createdAt: String = "",

    @SerialName("updated_at")
    val updatedAt: String = "",
)

fun AnnouncementsItem.toDomain(): Announcement {
    return Announcement(
        id = this.id,
        profileUrl = resolveStorageUrl(this.userItem?.profileUrl),
        username = this.userItem?.fullName?.ifBlank { this.userItem.username }
            ?: this.userItem?.username
            ?: "Chevalier Lab",
        timeStamp = this.createdAt,
        title = this.title,
        content = this.content,
        imageUrl = resolveStorageUrl(this.imageUrl)
    )
}
