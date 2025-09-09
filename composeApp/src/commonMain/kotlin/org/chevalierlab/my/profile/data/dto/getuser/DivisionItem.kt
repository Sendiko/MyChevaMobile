package org.chevalierlab.my.profile.data.dto.getuser

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.profile.domain.models.Division

@Serializable
data class DivisionItem(

    @SerialName("name")
    val name: String,

    @SerialName("id")
    val id: Int,
)

fun DivisionItem.toDomain(): Division {
    return Division(
        name = name,
        id = id
    )
}