package org.chevalierlab.my.dashboard.presentation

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
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.core.ui.utils.asUiText
import org.chevalierlab.my.dashboard.domain.DashboardRepository
import org.chevalierlab.my.meeting.core.domain.Meeting
import org.chevalierlab.my.meeting.main.presentation.MeetingUi
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class DashboardViewModel(
    private val repository: DashboardRepository,
) : ViewModel() {

    private val _token = repository.getToken()
    private val _userId = repository.getUserId()
    private val _state = MutableStateFlow(DashboardState())
    val state = combine(_token, _userId, _state) { token, userId, state ->
        state.copy(
            token = token,
            userId = userId,
        )
    }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            DashboardState()
        )

    init {
        _state.update { it.copy(isLoading = true) }
    }

    fun onEvent(event: DashboardEvent) {
        when (event) {
            DashboardEvent.OnClearState -> clearState()
            is DashboardEvent.GetUserData -> getUserData(event.token, event.userId)
            is DashboardEvent.GetEventData -> getEventData(event.token)
            DashboardEvent.OnRefresh -> refresh()
        }
    }

    private fun refresh() {
        val currentState = state.value
        if (currentState.token.isBlank() || currentState.userId.isBlank()) return
        _state.update { it.copy(isRefreshing = true) }
        viewModelScope.launch(Dispatchers.IO) {
            repository.getUser(currentState.token, currentState.userId)
                .onSuccess { user ->
                    val nameParts = user.data.fullName.trim().split(" ").filter { it.isNotBlank() }
                    val firstName = nameParts.firstOrNull().orEmpty()
                    val name = if ((firstName == "Muhammad" || firstName == "Mochammad") && nameParts.size > 1) {
                        nameParts[1]
                    } else {
                        firstName
                    }
                    _state.update {
                        it.copy(
                            name = name,
                            profileUrl = user.profileUrl,
                            divisionId = user.data.division.id.toString()
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isRequestFailed = true,
                            notificationMessage = error.asUiText()
                        )
                    }
                }

            repository.getEvents(currentState.token)
                .onSuccess { result ->
                    val divisionIdInt = _state.value.divisionId.toIntOrNull()
                    val filtered = if (divisionIdInt != null) {
                        filterEvents(result, divisionIdInt).map { MeetingUi.fromDomain(it) }
                    } else {
                        emptyList()
                    }
                    _state.update {
                        it.copy(
                            latestEvent = filtered.firstOrNull(),
                            weeklyEvents = filtered,
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isRequestFailed = true,
                            notificationMessage = error.asUiText()
                        )
                    }
                }

            _state.update { it.copy(isRefreshing = false) }
        }
    }

    private fun clearState() {
        _state.update {
            it.copy(
                isLoading = false,
                isRefreshing = false,
                isRequestFailed = false,
                notificationMessage = UiText.DynamicString("")
            )
        }
    }

    @OptIn(ExperimentalTime::class)
    fun filterEvents(events: List<Meeting>, userDivisionId: Int): List<Meeting> {
        val today: LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault())
        val nextWeek = today.plus(7, kotlinx.datetime.DateTimeUnit.DAY)

        val filteredEvents = events.filter { event ->
            event.divisionId == userDivisionId &&
                LocalDate.parse(event.date.substringBefore("T")) in today..nextWeek
        }
        return filteredEvents.ifEmpty { emptyList() }
    }

    private fun getEventData(token: String) {
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.getEvents(token)
                .onSuccess { result ->
                    val divisionIdInt = _state.value.divisionId.toIntOrNull()
                    val filtered = if (divisionIdInt != null) {
                        filterEvents(result, divisionIdInt).map { MeetingUi.fromDomain(it) }
                    } else {
                        emptyList()
                    }
                    _state.update {
                        it.copy(
                            latestEvent = filtered.firstOrNull(),
                            weeklyEvents = filtered,
                            isLoading = false
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isRequestFailed = true,
                            isLoading = false,
                            notificationMessage = error.asUiText()
                        )
                    }
                }
        }
    }

    private fun getUserData(token: String, userId: String) {
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch(Dispatchers.IO) {
            repository.getUser(token, userId)
                .onSuccess { user ->
                    val nameParts = user.data.fullName.trim().split(" ").filter { it.isNotBlank() }
                    val firstName = nameParts.firstOrNull().orEmpty()
                    val name = if ((firstName == "Muhammad" || firstName == "Mochammad") && nameParts.size > 1) {
                        nameParts[1]
                    } else {
                        firstName
                    }
                    _state.update {
                        it.copy(
                            name = name,
                            profileUrl = user.profileUrl,
                            isLoading = false,
                            divisionId = user.data.division.id.toString()
                        )
                    }
                }.onError { error ->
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
}
