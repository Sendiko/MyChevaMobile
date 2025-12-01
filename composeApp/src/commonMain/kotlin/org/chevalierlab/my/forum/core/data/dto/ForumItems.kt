package org.chevalierlab.my.forum.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.core.domain.Forum
import org.chevalierlab.my.forum.main.data.dto.UserItemWithDataOnly
import org.chevalierlab.my.forum.main.data.dto.toDomain

@Serializable
data class ForumItems(

    @SerialName("createdAt")
    val createdAt: String,

    @SerialName("id")
    val id: Int,

    @SerialName("userId")
    val userId: Int,

    @SerialName("user")
    val userItemWithDataOnly: UserItemWithDataOnly,

    @SerialName("Replies")
    val replies: List<RepliesItem>,

    @SerialName("content")
    val content: String,

    @SerialName("updatedAt")
    val updatedAt: String,
)

fun ForumItems.toDomain(): Forum {
    return Forum(
        id = id.toString(),
        profileUrl = userItemWithDataOnly.profileUrl,
        user = userItemWithDataOnly.toDomain(),
        time = createdAt,
        content = content,
        comment = replies.size.toString()
    )
}