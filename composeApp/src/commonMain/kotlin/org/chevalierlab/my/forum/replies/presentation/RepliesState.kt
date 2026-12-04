package org.chevalierlab.my.forum.replies.presentation

import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.forum.core.domain.Forum
import org.chevalierlab.my.forum.replies.domain.Replies

data class RepliesState(
    val replies: List<Replies> = emptyList(),
    val post: Forum? = null,
    val isError: Boolean = false,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val isLoading: Boolean = false,
    val totalComment: Int = 0,
    val userProfileUrl: String = "",
    val commentText: String = "",
    val userId: String = "",
    val token: String = "",
    val isReplyPosted: Boolean = false,
    val isRefreshing: Boolean = false,
)
