package org.chevalierlab.my.meeting.main.presentation

import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.meeting.main.presentation.MeetingUi

data class MeetingsState(
    val meetings: List<MeetingUi> = emptyList(),
    val isLoading: Boolean = true,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val isRequestFailed: Boolean = false,
    val token: String = "",
    val searchText: String = "",
    val isRefreshing: Boolean = false,
)
