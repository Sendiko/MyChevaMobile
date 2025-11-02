package org.chevalierlab.my.announcement.main.presentation

import org.chevalierlab.my.core.ui.utils.UiText

data class AnnouncementState(
    val announcements: List<org.chevalierlab.my.announcement.main.presentation.AnnouncementUi> = emptyList(),
    val isLoading: Boolean = true,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val isRequestError: Boolean = false,
    val token: String = "",
)
