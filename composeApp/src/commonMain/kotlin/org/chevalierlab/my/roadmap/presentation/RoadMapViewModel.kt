package org.chevalierlab.my.roadmap.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mycheva.app.roadmap.presentation.RoadMapEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.core.ui.utils.asUiText
import org.chevalierlab.my.roadmap.domain.RoadMapRepository

class RoadMapViewModel(
    private val repository: RoadMapRepository,
) : ViewModel() {

    private val _token = repository.getToken()
    private val _state = MutableStateFlow(RoadMapState())
    val state = combine(_token, _state) { token, state ->
        state.copy(token = token)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), RoadMapState())

    fun onEvent(event: RoadMapEvent) {
        when (event) {
            RoadMapEvent.OnClearState -> clearState()
            is RoadMapEvent.OnLoadData -> loadData(event.token, event.divisionId)
            is RoadMapEvent.OnRefresh -> refresh(event.divisionId)
        }
    }

    private fun refresh(divisionId: String) {
        val token = state.value.token
        if (token.isBlank() || divisionId.isBlank()) return
        _state.update { it.copy(isRefreshing = true) }
        viewModelScope.launch(Dispatchers.IO) {
            repository.getRoadMaps(token)
                .onSuccess { result ->
                    _state.update { state ->
                        state.copy(
                            roadMaps = result.filter { roadmaps ->
                                roadmaps.divisionId.toString() == divisionId
                            }.map { RoadMapUi.fromDomain(it) },
                            isRefreshing = false
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isRequestFailed = true,
                            notificationMessage = error.asUiText(),
                            isRefreshing = false
                        )
                    }
                }
        }
    }

    private fun loadData(token: String, divisionId: String) {
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch(Dispatchers.IO) {
            repository.getRoadMaps(token)
                .onSuccess { result ->
                    _state.update { state ->
                        state.copy(
                            roadMaps = result.filter { roadmaps ->
                                roadmaps.divisionId.toString() == divisionId
                            }.map { RoadMapUi.fromDomain(it) },
                            isLoading = false
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isRequestFailed = true,
                            notificationMessage = error.asUiText(),
                            isLoading = false
                        )
                    }
                }
        }
    }

    private fun clearState() {
        _state.update {
            it.copy(
                isLoading = false,
                isRefreshing = false,
                isRequestFailed = false,
                notificationMessage = UiText.DynamicString(""),
            )
        }
    }
}
