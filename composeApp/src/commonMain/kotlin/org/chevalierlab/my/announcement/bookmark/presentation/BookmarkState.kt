package org.chevalierlab.my.announcement.bookmark.presentation

data class BookmarkState(
    val bookmarks: List<BookmarkUi> = emptyList(),
    val isLoading: Boolean = false,
    val notificationMessage: String = "",
    val isRequestError: Boolean = false,
    val isRefreshing: Boolean = false,
)
