package org.chevalierlab.my.meeting.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.meeting.core.domain.Meeting

@Serializable
data class MeetingsItem(

    @SerialName("id")
    val id: Int,

    @SerialName("division_id")
    val divisionId: Int,

    @SerialName("division_name")
    val divisionName: String? = null,

    @SerialName("name")
    val name: String,

    @SerialName("description")
    val desc: String = "",

    @SerialName("event_type")
    val type: String,

    @SerialName("details")
    val details: String = "",

    @SerialName("date")
    val date: String,

    @SerialName("time")
    val time: String,

    @SerialName("created_at")
    val createdAt: String = "",

    @SerialName("updated_at")
    val updatedAt: String = "",
)

fun MeetingsItem.toDomain(): Meeting {
    return Meeting(
        name = name,
        date = date,
        time = time,
        type = type,
        place = details,
        id = id.toString(),
        divisionId = divisionId,
        description = desc
    )
}
