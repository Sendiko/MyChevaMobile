package org.chevalierlab.my.profile.presentation

import org.chevalierlab.my.core.ui.utils.UiText

data class ProfileState(
    val id: String = "",
    val imageUrl: String = "",
    val username: String = "",
    val password: String = "",
    val name: String = "",
    val email: String = "",
    val nim: String = "",
    val faculty: String = "",
    val major: String = "",
    val division: String = "",
    val token: String = "",
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val isLogoutSuccess: Boolean = false,
    val isEditingUsername: Boolean = false,
    val isLoadingUsername: Boolean = false,
    val isEditUsernameSuccess: Boolean = false,
    val isChangingPassword: Boolean = false,
    val isLoadingPassword: Boolean = false,
    val isPasswordNotMatch: Boolean = false,
    val isChangingPasswordSuccess: Boolean = false,
    val isRefreshing: Boolean = false,
)
