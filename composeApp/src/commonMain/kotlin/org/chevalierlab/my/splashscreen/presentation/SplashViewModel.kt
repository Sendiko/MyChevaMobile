package org.chevalierlab.my.splashscreen.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import org.chevalierlab.my.splashscreen.domain.SplashRepository

class SplashViewModel(
    repository: SplashRepository,
) : ViewModel() {

    private val _token = repository.getToken()
    private val _state = MutableStateFlow(SplashScreenState())
    val state = combine(_token, _state) { token, state ->
        state.copy(
            token = token
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SplashScreenState())

}