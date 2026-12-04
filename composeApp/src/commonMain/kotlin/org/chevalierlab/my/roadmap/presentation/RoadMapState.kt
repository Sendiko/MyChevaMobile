package org.chevalierlab.my.roadmap.presentation

import org.chevalierlab.my.core.ui.utils.UiText

data class RoadMapState(
    val roadMaps: List<RoadMapUi> = emptyList(),
    val isLoading: Boolean = true,
    val isRequestFailed: Boolean = false,
    val notificationMessage: UiText = UiText.DynamicString(""),
    val token: String = "",
    val divisionId: String = "",
    val isRefreshing: Boolean = false,
)
