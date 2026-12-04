package org.chevalierlab.my.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthUserDto(
    @SerialName("id")
    val id: Int,

    @SerialName("username")
    val username: String,

    @SerialName("full_name")
    val fullName: String = "",

    @SerialName("email")
    val email: String = "",

    @SerialName("nim")
    val nim: String? = null,

    @SerialName("faculty")
    val faculty: String? = null,

    @SerialName("major")
    val major: String? = null,

    @SerialName("profile_url")
    val profileUrl: String? = null,

    @SerialName("role_id")
    val roleId: Int = 0,

    @SerialName("role_name")
    val roleName: String? = null,

    @SerialName("division_id")
    val divisionId: Int? = null,

    @SerialName("division_name")
    val divisionName: String? = null,

    @SerialName("is_core")
    val isCore: Boolean = false,

    @SerialName("is_mentor")
    val isMentor: Boolean = false,

    @SerialName("is_student")
    val isStudent: Boolean = false,
)
