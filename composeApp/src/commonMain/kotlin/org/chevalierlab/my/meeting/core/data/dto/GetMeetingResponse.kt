package org.chevalierlab.my.meeting.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.attendance.data.dto.AttendanceDto

@Serializable
data class GetMeetingResponse(

    @SerialName("data")
    val event: MeetingsItem,

    @SerialName("attendances")
    val attendances: List<AttendanceDto> = emptyList(),
)
