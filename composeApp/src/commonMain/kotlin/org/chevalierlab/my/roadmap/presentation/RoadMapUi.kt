package org.chevalierlab.my.roadmap.presentation

import org.chevalierlab.my.roadmap.domain.models.RoadMap

data class RoadMapUi(
    val divisionId: Int,
    val title: String,
    val desc: String,
) {
    companion object {
        fun fromDomain(roadMap: RoadMap): RoadMapUi {
            return RoadMapUi(
                divisionId = roadMap.divisionId,
                title = roadMap.title,
                desc = roadMap.desc
            )
        }
    }
}
