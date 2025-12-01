package org.chevalierlab.my.forum.replies.domain

import org.chevalierlab.my.forum.main.domain.models.UserOnly

data class Replies(
    val id: Int,
    val userId: Int,
    val forumId: Int,
    val content: String,
    val user: UserOnly,
    val time: String,
)