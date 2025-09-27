package org.chevalierlab.my.forum.replies.domain

import org.chevalierlab.my.forum.core.domain.UserWithRole

data class Replies(
    val id: Int,
    val userId: Int,
    val forumId: Int,
    val content: String,
    val user: UserWithRole,
    val time: String,
)