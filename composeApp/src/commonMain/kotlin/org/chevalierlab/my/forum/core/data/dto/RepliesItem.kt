package org.chevalierlab.my.forum.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.main.data.dto.UserItemWithDataOnly
import org.chevalierlab.my.forum.main.data.dto.toDomain
import org.chevalierlab.my.forum.replies.domain.Replies

@Serializable
data class RepliesItem(

    @SerialName("createdAt")
    val createdAt: String,

    @SerialName("id")
    val id: Int,

    @SerialName("userId")
    val userId: Int,

    @SerialName("forumId")
    val forumId: Int,

    @SerialName("content")
    val content: String,

    @SerialName("updatedAt")
    val updatedAt: String,

    @SerialName("user")
    val userItemWithData: UserItemWithDataOnly
)

fun RepliesItem.toDomain(): Replies {
    return Replies(
        id = id,
        userId = userId,
        forumId = forumId,
        content = content,
        user = userItemWithData.toDomain(),
        time = createdAt
    )
}

