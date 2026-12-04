package org.chevalierlab.my.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MenuDto(
    @SerialName("id")
    val id: Int,

    @SerialName("slug")
    val slug: String,

    @SerialName("name")
    val name: String,

    @SerialName("path")
    val path: String,

    @SerialName("sort_order")
    val sortOrder: Int = 0,
)
