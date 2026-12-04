package org.chevalierlab.my.forum.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.main.data.dto.UserItemWithDataOnly
import org.chevalierlab.my.forum.main.data.dto.toDomain
import org.chevalierlab.my.forum.main.domain.models.UserDataOnly
import org.chevalierlab.my.forum.main.domain.models.UserOnly
import org.chevalierlab.my.forum.replies.domain.Replies

@Serializable
data class RepliesItem(

    @SerialName("id")
    val id: Int,

    @SerialName("user_id")
    val userId: Int,

    @SerialName("forum_id")
    val forumId: Int,

    @SerialName("content")
    val content: String,

    @SerialName("author")
    val userItemWithData: UserItemWithDataOnly? = null,

    @SerialName("created_at")
    val createdAt: String = "",

    @SerialName("updated_at")
    val updatedAt: String = "",
)

fun RepliesItem.toDomain(): Replies {
    val user = userItemWithData?.toDomain() ?: UserOnly(
        id = userId,
        name = "anggota",
        profileUrl = "",
        data = UserDataOnly(
            fullName = "Anggota",
            nim = "",
            email = "",
            major = "",
            faculty = "",
            division = 0,
        )
    )
    return Replies(
        id = id,
        userId = userId,
        forumId = forumId,
        content = content,
        user = user,
        time = createdAt
    )
}
