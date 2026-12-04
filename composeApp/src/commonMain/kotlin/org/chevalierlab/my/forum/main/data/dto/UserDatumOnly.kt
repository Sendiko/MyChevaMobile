package org.chevalierlab.my.forum.main.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.main.domain.models.UserDataOnly

@Serializable
data class UserDatumOnly(

    @SerialName("id")
    val id: Int = 0,

    @SerialName("user_id")
    val userId: Int = 0,

    @SerialName("full_name")
    val fullName: String = "",

    @SerialName("nim")
    val nim: String? = null,

    @SerialName("email")
    val email: String = "",

    @SerialName("major")
    val major: String? = null,

    @SerialName("faculty")
    val faculty: String? = null,

    @SerialName("division_id")
    val divisionId: Int? = null,

    @SerialName("profile_url")
    val imageUrl: String? = null,
)

fun UserDatumOnly.toDomain(): UserDataOnly {
    return UserDataOnly(
        nim = nim ?: "",
        major = major ?: "",
        faculty = faculty ?: "",
        division = divisionId ?: 0,
        email = email,
        fullName = fullName
    )
}
