package org.chevalierlab.my.announcement.bookmark.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.chevalierlab.my.announcement.core.domain.AnnouncementRepository

class BookmarkViewModel(
    private val repository: AnnouncementRepository
) : ViewModel() {

    private val _bookmarks = repository.loadAnnouncements()
    private val _state = MutableStateFlow(BookmarkState())
    val state = combine(_state, _bookmarks) { state, bookmarks ->
        state.copy(bookmarks = bookmarks.map { BookmarkUi.fromAnnouncement(it) })
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), BookmarkState())

    fun onEvent(event: BookmarkEvent) {
        when (event) {
            is BookmarkEvent.OnRemoveBookmark -> removeBookmark(event.bookmark)
            BookmarkEvent.OnRefresh -> refresh()
        }
    }

    private fun refresh() {
        _state.update { it.copy(isRefreshing = true) }
        viewModelScope.launch {
            delay(300)
            _state.update { it.copy(isRefreshing = false) }
        }
    }

    private fun removeBookmark(bookmark: BookmarkUi) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.removeBookmark(bookmark.toAnnouncement())
        }
    }

}