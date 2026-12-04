package org.chevalierlab.my.attendance.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.core.network.dto.UserDto
import org.chevalierlab.my.meeting.core.data.dto.MeetingsItem

@Serializable
data class AttendanceDto(

    @SerialName("id")
    val id: Int,

    @SerialName("user_id")
    val userId: Int,

    @SerialName("event_id")
    val eventId: Int,

    @SerialName("status")
    val status: String,

    @SerialName("user")
    val user: UserDto? = null,

    @SerialName("event")
    val event: MeetingsItem? = null,

    @SerialName("created_at")
    val createdAt: String = "",

    @SerialName("updated_at")
    val updatedAt: String = "",
)

@Serializable
data class AttendanceResponse(

    @SerialName("data")
    val data: AttendanceDto,
) {
    val message: String
        get() = "Presensi berhasil dicatat."
}
