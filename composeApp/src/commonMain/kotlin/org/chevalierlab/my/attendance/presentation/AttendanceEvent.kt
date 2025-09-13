package org.chevalierlab.my.attendance.presentation

sealed class AttendanceEvent {
    data class OnEventIdRead(val token: String, val eventId: String, val userId: String): AttendanceEvent()
    data object OnClearState: AttendanceEvent()
    data class OnFlashClicked(val isFlashOn: Boolean): AttendanceEvent()
}