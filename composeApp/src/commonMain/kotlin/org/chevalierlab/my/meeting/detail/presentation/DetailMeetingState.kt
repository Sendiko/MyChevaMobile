package org.chevalierlab.my.meeting.detail.presentation

import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.meeting.main.presentation.MeetingUi

data class DetailMeetingState(
    val token: String = "",
    val meeting: MeetingUi? = null,
    val isLoading: Boolean = false,
    val isRequestFailed: Boolean = false,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val isRefreshing: Boolean = false,
)
