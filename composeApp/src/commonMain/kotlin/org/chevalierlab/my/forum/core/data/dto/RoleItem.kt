package org.chevalierlab.my.forum.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.core.domain.Role

@Serializable
data class RoleItem(

    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("menu_ids")
    val menuIds: List<Int> = emptyList(),

    @SerialName("created_at")
    val createdAt: String = "",

    @SerialName("updated_at")
    val updatedAt: String = "",
)

fun RoleItem.toDomain(): Role {
    return Role(
        id = id,
        name = name
    )
}
