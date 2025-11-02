package org.chevalierlab.my.announcement.main.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import org.chevalierlab.my.announcement.main.domain.AnnouncementRepository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.chevalierlab.my.announcement.main.domain.models.Announcement
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.core.ui.utils.asUiText

class AnnouncementViewModel(
    private val repo: org.chevalierlab.my.announcement.main.domain.AnnouncementRepository,
) : ViewModel() {

    private val _token = repo.getToken()
    private val _state = MutableStateFlow(_root_ide_package_.org.chevalierlab.my.announcement.main.presentation.AnnouncementState())
    val state = combine(_token, _state) { token, state ->
        state.copy(token = token)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),
        _root_ide_package_.org.chevalierlab.my.announcement.main.presentation.AnnouncementState()
    )

    fun onEvent(event: org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent) {
        when (event) {
            _root_ide_package_.org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent.OnClearState -> clearState()

            is org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent.OnAddBookmark -> addBookmark(event.announcement)

            is org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent.OnLoadAnnouncements -> loadAnnouncements(event.token)
        }
    }

    private fun addBookmark(announcement: org.chevalierlab.my.announcement.main.domain.models.Announcement) {

        viewModelScope.launch(Dispatchers.IO) {
            val save = repo.addBookmark(announcement)
            if (save)
                _state.update {
                    it.copy(
                        notificationMessage = UiText.DynamicString("Successfully saved to bookmark.")
                    )
                }
            else _state.update {
                it.copy(
                    notificationMessage = UiText.DynamicString("Can't save to bookmark"),
                    isRequestError = true
                )
            }
        }
    }

    private fun clearState() {
        _state.update {
            it.copy(
                isLoading = false,
                notificationMessage = UiText.DynamicString(""),
                isRequestError = false,
            )
        }
    }

    private fun loadAnnouncements(token: String) {
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch(Dispatchers.IO) {
            repo.fetchAnnouncements(token)
                .onSuccess { result ->
                    _state.update { state ->
                        state.copy(
                            announcements = result.map { _root_ide_package_.org.chevalierlab.my.announcement.main.presentation.AnnouncementUi.Companion.fromDomain(it) },
                            isLoading = false
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            notificationMessage = error.asUiText(),
                            isRequestError = true,
                            isLoading = false
                        )
                    }
                }
        }
    }

}