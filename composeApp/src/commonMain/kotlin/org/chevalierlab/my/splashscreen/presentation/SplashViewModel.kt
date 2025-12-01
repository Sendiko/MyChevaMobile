package org.chevalierlab.my.splashscreen.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.splashscreen.domain.SplashRepository

class SplashViewModel(
    private val repository: SplashRepository,
) : ViewModel() {

    private val _token = repository.getToken()
    private val _state = MutableStateFlow(SplashScreenState())
    val state = combine(_token, _state) { token, state ->
        state.copy(token = token)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SplashScreenState())

    fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.OnGetLatestAppVersion -> getLatestAppVer()
        }
    }

    private fun getLatestAppVer() {
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.getLatestAppVersion(_state.value.token)
                .onSuccess { result ->
                    _state.update { it.copy(appVersion = result, isLoading = false) }
                }
                .onError { _state.update { it.copy(isLoading = false) } }
        }
    }

}