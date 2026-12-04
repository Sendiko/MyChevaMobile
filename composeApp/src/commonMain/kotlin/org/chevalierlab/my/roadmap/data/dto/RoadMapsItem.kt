package org.chevalierlab.my.roadmap.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.roadmap.domain.models.RoadMap

@Serializable
data class RoadmapsItem(

    @SerialName("id")
    val id: Int,

    @SerialName("division_id")
    val divisionId: Int,

    @SerialName("division_name")
    val divisionName: String? = null,

    @SerialName("title")
    val title: String,

    @SerialName("description")
    val desc: String = "",

    @SerialName("sort_order")
    val sortOrder: Int = 0,

    @SerialName("created_at")
    val createdAt: String = "",

    @SerialName("updated_at")
    val updatedAt: String = "",
)

fun RoadmapsItem.toDomain(): RoadMap {
    return RoadMap(
        divisionId = divisionId,
        title = title,
        desc = desc
    )
}
