package org.chevalierlab.my.announcement.bookmark.presentation

sealed class BookmarkEvent {
    data class OnRemoveBookmark(val bookmark: BookmarkUi) : BookmarkEvent()
    data object OnRefresh : BookmarkEvent()
}
