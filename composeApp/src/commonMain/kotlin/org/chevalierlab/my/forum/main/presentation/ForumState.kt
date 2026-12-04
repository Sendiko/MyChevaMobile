package org.chevalierlab.my.forum.main.presentation

import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.forum.core.domain.Forum

data class ForumState(
    val forums: List<Forum> = emptyList(),
    val isLoading: Boolean = true,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val isRequestError: Boolean = false,
    val token: String = "",
    val searchText: String = "",
    val isRefreshing: Boolean = false,
)
