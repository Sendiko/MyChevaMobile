package org.chevalierlab.my.announcement.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserItem(

    @SerialName("profileUrl")
    val profileUrl: String?,

    @SerialName("password")
    val password: String,

    @SerialName("roleId")
    val roleId: Int,

    @SerialName("name")
    val name: String,

    @SerialName("id")
    val id: Int,
)
