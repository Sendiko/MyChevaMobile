package org.chevalierlab.my.forum.replies.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.core.data.dto.ForumItems

@Serializable
data class GetForumResponse(

    @SerialName("forum")
    val forumItems: ForumItems,

    @SerialName("message")
    val message: String,

    @SerialName("status")
    val status: Int,
)