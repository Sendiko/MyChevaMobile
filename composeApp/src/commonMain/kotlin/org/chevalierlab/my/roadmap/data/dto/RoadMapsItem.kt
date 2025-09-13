package org.chevalierlab.my.roadmap.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.roadmap.domain.models.RoadMap

@Serializable
data class RoadmapsItem(

    @SerialName("createdAt")
    val createdAt: String,

    @SerialName("id")
    val id: Int,

    @SerialName("divisionId")
    val divisionId: Int,

    @SerialName("title")
    val title: String,

    @SerialName("desc")
    val desc: String,

    @SerialName("updatedAt")
    val updatedAt: String,
)

fun RoadmapsItem.toDomain(): RoadMap {
    return RoadMap(
        divisionId = divisionId,
        title = title,
        desc = desc
    )
}
