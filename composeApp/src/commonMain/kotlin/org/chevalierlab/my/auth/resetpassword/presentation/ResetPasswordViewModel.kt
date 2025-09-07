package org.chevalierlab.my.auth.resetpassword.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.chevalierlab.my.auth.resetpassword.data.repository.ResetPasswordRepositoryImpl
import org.chevalierlab.my.core.network.utils.onError
import org.chevalierlab.my.core.network.utils.onSuccess
import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.core.ui.utils.asUiText

class ResetPasswordViewModel(
    private val repository: ResetPasswordRepositoryImpl,
) : ViewModel() {
    private val _state = MutableStateFlow(ResetPasswordState())
    val state = _state.asStateFlow()

    fun onEvent(event: ResetPasswordEvent) {
        when (event) {
            is ResetPasswordEvent.OnEmailTextChange -> changeEmail(event.email)
            is ResetPasswordEvent.OnResetPassword -> resetPassword(event.token, event.email)
            ResetPasswordEvent.OnEmailCleared -> clearEmailText()
            ResetPasswordEvent.ClearState -> clearState()
        }
    }

    private fun clearState() {
        _state.update { ResetPasswordState() }
    }

    private fun resetPassword(token: String, email: String) {
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch(Dispatchers.IO) {
            repository.resetPassword(email)
                .onSuccess { result ->
                    _state.update {
                        it.copy(
                            isRequestSuccess = true,
                            isLoading = false,
                            notificationMessage = UiText.DynamicString(result)
                        )
                    }
                }
                .onError { error ->
                    _state.update { it.copy(isLoading = false) }
                    _state.update {
                        it.copy(isRequestFailed = true, notificationMessage = error.asUiText())
                    }
                }
        }
    }

    private fun clearEmailText() {
        _state.update {
            it.copy(emailText = "")
        }
    }

    private fun changeEmail(email: String) {
        _state.update {
            it.copy(emailText = email)
        }
    }

}