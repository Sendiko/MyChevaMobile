package org.chevalierlab.my.auth.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.chevalierlab.my.auth.login.domain.LoginRepository
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.core.ui.utils.TextFieldError
import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.core.ui.utils.asUiText

class LoginViewModel(
    private val repository: LoginRepository,
) : ViewModel() {

    private val _fcmToken = repository.getFcmToken()
    private val _state = MutableStateFlow(LoginState())
    val state = combine(_state, _fcmToken) { state, fcmToken ->
        state.copy(
            fcmToken = fcmToken
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), LoginState())

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.OnUsernameChanged -> changeUsernameText(event.username)
            is LoginEvent.OnPasswordChanged -> changePasswordText(event.password)
            is LoginEvent.OnPasswordVisibilityToggle -> changePasswordVisibility(event.isVisible)
            LoginEvent.OnLogin -> login()
            LoginEvent.OnUsernameCleared -> clearUsername()
            LoginEvent.OnClearState -> clearState()
        }
    }

    private fun clearState() {
        _state.update {
            it.copy(
                notificationMessage = UiText.DynamicString(""),
                isLoading = false,
                isSignInFailed = false,
            )
        }
    }

    private fun login() {
        if (state.value.usernameText.isBlank()) {
            _state.update {
                it.copy(
                    usernameTextState = TextFieldError(
                        isError = true,
                        errorMessage = "Username can't be null."
                    )
                )
            }
            return
        }
        if (state.value.passwordText.isBlank()) {
            _state.update {
                it.copy(
                    passwordTextState = TextFieldError(
                        isError = true,
                        errorMessage = "Password can't be null."
                    )
                )
            }
            return
        }
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch(Dispatchers.IO) {
            repository.login(state.value.usernameText, state.value.passwordText, state.value.fcmToken)
                .onSuccess { result ->
                    repository.saveToken(result.token)
                    repository.saveUserId(result.id.toString())
                    _state.update {
                        it.copy(
                            isLoading = false,
                            isSignInSuccessful = true,
                            notificationMessage = UiText.DynamicString("Selamat datang, ${result.name}")
                        )
                    }
                }
                .onError { error ->
                    when (error) {
                        DataError.Remote.NOT_FOUND -> _state.update {
                            it.copy(
                                isLoading = false,
                                isSignInFailed = true,
                                notificationMessage = UiText.DynamicString("User not found.")
                            )
                        }

                        DataError.Remote.UNAUTHORIZED -> _state.update {
                            it.copy(
                                isLoading = false,
                                isSignInFailed = true,
                                notificationMessage = UiText.DynamicString("Password not matched.")
                            )
                        }

                        else -> _state.update {
                            it.copy(
                                isLoading = false,
                                isSignInFailed = true,
                                notificationMessage = error.asUiText()
                            )
                        }
                    }
                }
        }
    }

    private fun clearUsername() {
        _state.update { it.copy(usernameText = "") }
    }

    private fun changePasswordVisibility(isVisible: Boolean) {
        _state.update { it.copy(isPasswordVisible = isVisible) }
    }

    private fun changePasswordText(password: String) {
        _state.update { it.copy(passwordText = password) }
    }

    private fun changeUsernameText(username: String) {
        _state.update { it.copy(usernameText = username) }
    }
}