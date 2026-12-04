package org.chevalierlab.my.forum.replies.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.core.network.dto.PaginatorDto
import org.chevalierlab.my.forum.core.data.dto.ForumItems
import org.chevalierlab.my.forum.core.data.dto.RepliesItem

@Serializable
data class GetForumResponse(

    @SerialName("data")
    val forumItems: ForumItems,

    @SerialName("replies")
    val replies: PaginatorDto<RepliesItem> = PaginatorDto(),
)
