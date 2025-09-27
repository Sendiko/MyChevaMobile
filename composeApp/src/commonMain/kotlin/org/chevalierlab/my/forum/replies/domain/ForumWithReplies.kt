package org.chevalierlab.my.forum.replies.domain

import org.chevalierlab.my.forum.core.domain.Forum

data class ForumWithReplies(
    val forum: Forum,
    val replies: List<Replies>
)
