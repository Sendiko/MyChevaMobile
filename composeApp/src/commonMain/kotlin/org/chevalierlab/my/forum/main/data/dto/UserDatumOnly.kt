package org.chevalierlab.my.forum.main.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.main.domain.models.UserDataOnly

@Serializable
data class UserDatumOnly(

	@SerialName("nim")
	val nim: String,

	@SerialName("major")
	val major: String,

	@SerialName("imageUrl")
	val imageUrl: String? = null,

	@SerialName("fullName")
	val fullName: String,

	@SerialName("id")
	val id: Int,

	@SerialName("divisionId")
	val divisionId: Int,

	@SerialName("userId")
	val userId: Int,

	@SerialName("email")
	val email: String,

	@SerialName("faculty")
	val faculty: String
)

fun UserDatumOnly.toDomain(): UserDataOnly {
    return UserDataOnly(
        nim = nim,
        major = major,
        faculty = faculty,
        division = divisionId,
        email = email,
        fullName = fullName
    )
}