package org.chevalierlab.my.forum.add.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.core.data.dto.ForumItems

@Serializable
data class ForumPostResponse(

    @SerialName("data")
    val data: ForumItems,
) {
    val message: String
        get() = "Postingan berhasil dibuat."
}
