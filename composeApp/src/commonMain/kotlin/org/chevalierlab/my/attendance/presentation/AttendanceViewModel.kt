package org.chevalierlab.my.attendance.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.chevalierlab.my.attendance.domain.AttendanceRepository
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.core.ui.utils.asUiText

class AttendanceViewModel(
    private val repository: AttendanceRepository,
) : ViewModel() {

    private val _token = repository.getToken()
    private val _userId = repository.getUserId()
    private val _state = MutableStateFlow(AttendanceState())
    val state = combine(_token, _userId, _state) { token, userId, state ->
        state.copy(
            token = token,
            userId = userId
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AttendanceState())

    fun onEvent(event: AttendanceEvent) {
        when (event) {
            AttendanceEvent.OnClearState -> clearState()
            is AttendanceEvent.OnEventIdRead -> postAttendance(
                event.token,
                event.eventId,
                event.userId
            )

            is AttendanceEvent.OnFlashClicked -> changeFlashState(event.isFlashOn)
        }
    }

    private fun changeFlashState(flashOn: Boolean) {
        println("AttendanceViewModel: flash state: $flashOn")
        _state.update { it.copy(isFlashOn = flashOn) }
    }

    private fun clearState() {
        _state.update {
            it.copy(
                isRequestSuccess = false,
                isRequestFailed = false,
                notificationMessage = UiText.DynamicString("")
            )
        }
    }

    private fun postAttendance(token: String, eventId: String, userId: String) =
        viewModelScope.launch(Dispatchers.IO) {
            if (!state.value.isScanning) {
                _state.update { it.copy(notificationMessage = UiText.DynamicString("Attendance successfully recorded.")) }
                return@launch
            }
            _state.update { it.copy(isLoading = true, isScanning = false) }
            repository.postAttendance(
                token = token,
                eventId = eventId,
                userId = userId,
            ).onSuccess { response ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        isScanning = false,
                        isRequestSuccess = true,
                        notificationMessage = UiText.DynamicString(response.message)
                    )
                }
            }.onError { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        isScanning = false,
                        notificationMessage = error.asUiText()
                    )
                }
            }
        }

}