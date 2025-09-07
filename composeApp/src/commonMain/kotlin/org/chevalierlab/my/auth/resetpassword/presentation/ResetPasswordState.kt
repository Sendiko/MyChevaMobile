package org.chevalierlab.my.auth.resetpassword.presentation

import org.chevalierlab.my.core.ui.utils.UiText

data class ResetPasswordState(
    val emailText: String = "",
    val isLoading: Boolean = false,
    val isRequestFailed: Boolean = false,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val token: String = "",
    val isRequestSuccess: Boolean = false,
    val userId: String = "",
)
