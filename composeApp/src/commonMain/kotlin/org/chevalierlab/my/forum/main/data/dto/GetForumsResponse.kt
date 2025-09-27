package org.chevalierlab.my.forum.main.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.core.data.dto.ForumItems

@Serializable
data class GetForumsResponse(

    @SerialName("forums")
    val forumItems: List<ForumItems>,

    @SerialName("message")
    val message: String,

    @SerialName("status")
    val status: Int,
)