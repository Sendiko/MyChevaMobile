package org.chevalierlab.my.meeting.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetMeetingsResponse(

    @SerialName("message")
	val message: String,

    @SerialName("events")
	val events: List<MeetingsItem>,

    @SerialName("status")
	val status: Int,
)
