package org.chevalierlab.my.forum.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.main.data.dto.UserItemWithDataOnly

@Serializable
data class UserItemWithData(

    @SerialName("id")
    val id: Int,

    @SerialName("username")
    val name: String,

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
)

fun UserItemWithData.toDomain(): UserItemWithDataOnly {
    return UserItemWithDataOnly(
        id = id,
        name = name,
        fullName = fullName,
        email = email,
        nim = nim,
        faculty = faculty,
        major = major,
        profileUrl = profileUrl,
        roleId = roleId,
        roleName = roleName,
        divisionId = divisionId,
        divisionName = divisionName,
    )
}
