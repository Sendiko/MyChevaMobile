package org.chevalierlab.my.forum.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.core.domain.Forum
import org.chevalierlab.my.forum.main.data.dto.UserItemWithDataOnly
import org.chevalierlab.my.forum.main.data.dto.toDomain
import org.chevalierlab.my.forum.main.domain.models.UserDataOnly
import org.chevalierlab.my.forum.main.domain.models.UserOnly

@Serializable
data class ForumItems(

    @SerialName("id")
    val id: Int,

    @SerialName("user_id")
    val userId: Int,

    @SerialName("content")
    val content: String,

    @SerialName("author")
    val userItemWithDataOnly: UserItemWithDataOnly? = null,

    @SerialName("replies_count")
    val repliesCount: Int = 0,

    @SerialName("replies")
    val replies: List<RepliesItem> = emptyList(),

    @SerialName("created_at")
    val createdAt: String = "",

    @SerialName("updated_at")
    val updatedAt: String = "",
)

fun ForumItems.toDomain(): Forum {
    val user = userItemWithDataOnly?.toDomain() ?: UserOnly(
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
    val commentCount = if (repliesCount > 0) repliesCount else replies.size
    return Forum(
        id = id.toString(),
        profileUrl = user.profileUrl,
        user = user,
        time = createdAt,
        content = content,
        comment = commentCount.toString()
    )
}
