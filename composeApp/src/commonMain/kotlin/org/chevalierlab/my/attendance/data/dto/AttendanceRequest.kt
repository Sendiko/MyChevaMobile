package org.chevalierlab.my.attendance.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AttendanceRequest(

    @SerialName("event_id")
    val eventId: Int,

    @SerialName("user_id")
    val userId: Int,

    @SerialName("status")
    val status: String,
)
