package org.chevalierlab.my.profile.data.dto.getuser

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.core.network.utils.resolveStorageUrl
import org.chevalierlab.my.profile.domain.models.Division
import org.chevalierlab.my.profile.domain.models.User
import org.chevalierlab.my.profile.domain.models.UserData

@Serializable
data class UserItem(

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

    @SerialName("created_at")
    val createdAt: String? = null,

    @SerialName("updated_at")
    val updatedAt: String? = null,
)

fun UserItem.toDomain(): User {
    return User(
        id = this.id,
        name = this.username,
        profileUrl = resolveStorageUrl(this.profileUrl),
        data = UserData(
            fullName = this.fullName,
            nim = this.nim ?: "",
            email = this.email,
            major = this.major ?: "",
            faculty = this.faculty ?: "",
            division = Division(
                id = this.divisionId ?: 0,
                name = this.divisionName ?: ""
            )
        )
    )
}
