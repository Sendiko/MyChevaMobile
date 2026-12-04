package org.chevalierlab.my.meeting.detail.presentation

sealed class DetailMeetingEvent {
    data class OnLoadSchedule(val token: String, val eventId: String): DetailMeetingEvent()
    data class OnRefresh(val eventId: String): DetailMeetingEvent()
    data object OnClearState: DetailMeetingEvent()
}