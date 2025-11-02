package org.chevalierlab.my.announcement.main.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.announcement.main.domain.models.Announcement

@Serializable
data class AnnouncementsItem(

    @SerialName("createdAt")
    val createdAt: String,

    @SerialName("imageUrl")
    val imageUrl: String?,

    @SerialName("id")
    val id: Int,

    @SerialName("title")
    val title: String,

    @SerialName("userId")
    val userId: Int,

    @SerialName("user")
    val userItem: UserItem,

    @SerialName("content")
    val content: String,

    @SerialName("updatedAt")
    val updatedAt: String,
)

fun AnnouncementsItem.toDomain(): Announcement {
    return Announcement(
        id = this.id,
        profileUrl = this.userItem.profileUrl ?: "",
        username = this.userItem.name,
        timeStamp = this.createdAt,
        title = this.title,
        content = this.content,
        imageUrl = this.imageUrl ?: ""
    )
}

