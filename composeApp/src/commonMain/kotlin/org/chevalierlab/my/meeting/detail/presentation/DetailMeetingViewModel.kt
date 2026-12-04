package org.chevalierlab.my.meeting.detail.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.core.ui.utils.asUiText
import org.chevalierlab.my.meeting.detail.domain.DetailMeetingRepository
import org.chevalierlab.my.meeting.main.presentation.MeetingUi

class DetailMeetingViewModel(
    private val repository: DetailMeetingRepository,
) : ViewModel() {

    private val _token = repository.getToken()
    private val _state = MutableStateFlow(DetailMeetingState())
    val state = combine(_token, _state) { token, state ->
        state.copy(token = token)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailMeetingState())

    fun onEvent(event: DetailMeetingEvent) {
        when (event) {
            DetailMeetingEvent.OnClearState -> clearState()
            is DetailMeetingEvent.OnLoadSchedule -> loadMeeting(event.token, event.eventId)
            is DetailMeetingEvent.OnRefresh -> refresh(event.eventId)
        }
    }

    private fun refresh(meetingId: String) = viewModelScope.launch(Dispatchers.IO) {
        val token = state.value.token
        if (token.isBlank() || meetingId.isBlank()) return@launch
        _state.update { it.copy(isRefreshing = true) }
        repository.getMeeting(token = token, meetingId = meetingId)
            .onSuccess { result ->
                _state.update {
                    it.copy(
                        meeting = MeetingUi.fromDomain(result),
                        isRefreshing = false
                    )
                }
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        isRefreshing = false,
                        isRequestFailed = true,
                        notificationMessage = error.asUiText()
                    )
                }
            }
    }

    private fun clearState() {
        _state.update {
            it.copy(
                notificationMessage = UiText.DynamicString(""),
                isLoading = false,
                isRefreshing = false,
                isRequestFailed = false
            )
        }
    }

    private fun loadMeeting(token: String, meetingId: String) =
        viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(isLoading = true) }
            repository.getMeeting(token = token, meetingId = meetingId)
                .onSuccess { result ->
                    _state.update {
                        it.copy(
                            meeting = MeetingUi.fromDomain(result),
                            isLoading = false
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            isRequestFailed = true,
                            notificationMessage = error.asUiText()
                        )
                    }
                }
        }

}