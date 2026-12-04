package org.chevalierlab.my.profile.data.dto.getuser

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.profile.domain.models.Division
import org.chevalierlab.my.profile.domain.models.UserData

@Serializable
data class UserDatum(

    @SerialName("id")
    val id: Int = 0,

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

    @SerialName("division_name")
    val divisionName: String? = null,
)

fun UserDatum.toDomain(): UserData {
    return UserData(
        nim = nim ?: "",
        major = major ?: "",
        faculty = faculty ?: "",
        division = Division(
            id = divisionId ?: 0,
            name = divisionName ?: ""
        ),
        email = email,
        fullName = fullName
    )
}
