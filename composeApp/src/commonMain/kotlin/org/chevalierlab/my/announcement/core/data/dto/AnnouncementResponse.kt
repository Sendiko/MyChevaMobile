package org.chevalierlab.my.announcement.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AnnouncementResponse(

    @SerialName("data")
    val announcements: List<AnnouncementsItem> = emptyList(),
)
