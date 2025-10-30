package org.chevalierlab.my.meeting.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.meeting.core.domain.Meeting

@Serializable
data class MeetingsItem(

    @SerialName("date")
    val date: String,

    @SerialName("createdAt")
    val createdAt: String,

    @SerialName("name")
    val name: String,

    @SerialName("details")
    val details: String,

    @SerialName("id")
    val id: Int,

    @SerialName("time")
    val time: String,

    @SerialName("divisionId")
    val divisionId: Int,

    @SerialName("type")
    val type: String,

    @SerialName("desc")
    val desc: String,

    @SerialName("updatedAt")
    val updatedAt: String,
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

