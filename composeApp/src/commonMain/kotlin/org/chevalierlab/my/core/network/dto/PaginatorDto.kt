package org.chevalierlab.my.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PaginatorLinkDto(
    @SerialName("url")
    val url: String? = null,

    @SerialName("label")
    val label: String = "",

    @SerialName("active")
    val active: Boolean = false,
)

@Serializable
data class PaginatorDto<T>(
    @SerialName("current_page")
    val currentPage: Int = 1,

    @SerialName("data")
    val data: List<T> = emptyList(),

    @SerialName("first_page_url")
    val firstPageUrl: String? = null,

    @SerialName("from")
    val from: Int? = null,

    @SerialName("last_page")
    val lastPage: Int = 1,

    @SerialName("last_page_url")
    val lastPageUrl: String? = null,

    @SerialName("links")
    val links: List<PaginatorLinkDto> = emptyList(),

    @SerialName("next_page_url")
    val nextPageUrl: String? = null,

    @SerialName("path")
    val path: String? = null,

    @SerialName("per_page")
    val perPage: Int = 15,

    @SerialName("prev_page_url")
    val prevPageUrl: String? = null,

    @SerialName("to")
    val to: Int? = null,

    @SerialName("total")
    val total: Int = 0,
)
