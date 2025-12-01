package org.chevalierlab.my.forum.replies.presentation

import org.chevalierlab.my.forum.main.domain.models.UserDataOnly
import org.chevalierlab.my.forum.replies.domain.Replies

data class RepliesUi(
    val id: String,
    val profileUrl: String,
    val username: String,
    val time: String,
    val content: String,
    val data: UserDataOnly
) {
    companion object {
        fun fromDomain(replies: Replies): RepliesUi {
            return RepliesUi(
                id = replies.id.toString(),
                profileUrl = replies.user.profileUrl,
                username = replies.user.name,
                time = replies.time,
                content = replies.content,
                data = replies.user.data
            )
        }
    }
}

