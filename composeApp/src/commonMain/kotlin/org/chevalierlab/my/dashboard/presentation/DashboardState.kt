package org.chevalierlab.my.dashboard.presentation

import org.chevalierlab.my.core.ui.utils.UiText
import org.chevalierlab.my.meeting.main.presentation.MeetingUi

data class DashboardState(
    val name: String = "",
    val profileUrl: String = "",
    val latestEvent: MeetingUi? = null,
    val weeklyEvents: List<MeetingUi> = emptyList(),
    val token: String = "",
    val userId: String = "",
    val isLoading: Boolean = true,
    val isRequestFailed: Boolean = false,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val divisionId: String = "",
    val isRefreshing: Boolean = false,
)
