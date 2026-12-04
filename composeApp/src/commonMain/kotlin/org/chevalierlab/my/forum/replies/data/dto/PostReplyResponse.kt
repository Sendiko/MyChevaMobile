package org.chevalierlab.my.forum.replies.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.core.data.dto.RepliesItem

@Serializable
data class PostReplyResponse(

    @SerialName("data")
    val data: RepliesItem,
) {
    val message: String
        get() = "Balasan berhasil dikirim."
}
