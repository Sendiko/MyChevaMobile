package org.chevalierlab.my.announcement.bookmark.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.chevalierlab.my.announcement.main.domain.AnnouncementRepository
import org.chevalierlab.my.announcement.main.domain.models.Announcement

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
        }
    }

    private fun removeBookmark(bookmark: BookmarkUi) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.removeBookmark(bookmark.toAnnouncement())
        }
    }

}