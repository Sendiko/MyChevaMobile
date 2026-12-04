package org.chevalierlab.my.profile.data.dto.getuser

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.profile.domain.models.Division

@Serializable
data class DivisionItem(

    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("users_count")
    val usersCount: Int? = null,

    @SerialName("created_at")
    val createdAt: String? = null,

    @SerialName("updated_at")
    val updatedAt: String? = null,
)

fun DivisionItem.toDomain(): Division {
    return Division(
        name = name,
        id = id
    )
}
