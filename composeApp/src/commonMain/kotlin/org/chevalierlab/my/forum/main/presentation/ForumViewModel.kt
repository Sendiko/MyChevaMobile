package org.chevalierlab.my.forum.main.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.core.ui.utils.asUiText
import org.chevalierlab.my.forum.main.domain.ForumRepository

class ForumViewModel(
    private val repository: ForumRepository,
) : ViewModel() {

    private val _token = repository.getToken()
    private val _state = MutableStateFlow(ForumState())
    val state = combine(_token, _state) { token, state ->
        state.copy(token = token)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ForumState())

    fun onEvent(event: ForumEvent) {
        when (event) {
            ForumEvent.OnClearNotification -> clearNotification()
            is ForumEvent.OnLoadForums -> loadForums(event.token)
            ForumEvent.OnClearFilter -> clearFilter()
            is ForumEvent.OnSearchTextChange -> searchForums(event.value)
            ForumEvent.OnRefresh -> refresh()
        }
    }

    private fun refresh() = viewModelScope.launch {
        val token = state.value.token
        if (token.isBlank()) return@launch
        _state.update { it.copy(isRefreshing = true) }
        repository.getForums(token)
            .onSuccess { result ->
                _state.update {
                    it.copy(
                        isRefreshing = false,
                        forums = result.reversed(),
                        searchText = ""
                    )
                }
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        notificationMessage = error.asUiText(),
                        isRequestError = true,
                        isRefreshing = false
                    )
                }
            }
    }

    private fun clearFilter() {
        loadForums(state.value.token)
        _state.update {
            it.copy(
                searchText = "",
            )
        }
    }

    private fun clearNotification() {
        _state.update {
            it.copy(
                isLoading = false,
                isRefreshing = false,
                isRequestError = false,
                notificationMessage = UiText.DynamicString("")
            )
        }
    }

    private fun searchForums(value: String) {
        _state.update { it.copy(searchText = value) }
        val searched = state.value.forums.filter { forumsItem ->
            forumsItem.user.name.contains(value) || forumsItem.content.contains(value)
        }
        _state.update {
            it.copy(
                forums = searched
            )
        }
    }

    private fun loadForums(token: String) = viewModelScope.launch {
        _state.update { it.copy(isLoading = true) }
        repository.getForums(token)
            .onSuccess { result ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        forums = result.reversed()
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