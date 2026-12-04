package org.chevalierlab.my.auth.login.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.auth.login.domain.models.UserWithToken
import org.chevalierlab.my.core.network.dto.AuthUserDto
import org.chevalierlab.my.core.network.dto.MenuDto
import org.chevalierlab.my.core.network.utils.resolveStorageUrl

typealias UserLoginItem = AuthUserDto

@Serializable
data class LoginResponse(

    @SerialName("token")
    val token: String,

    @SerialName("user")
    val userLoginItem: UserLoginItem,

    @SerialName("menus")
    val menus: List<MenuDto> = emptyList(),
)

fun LoginResponse.toDomain(): UserWithToken {
    return UserWithToken(
        id = userLoginItem.id,
        name = userLoginItem.fullName.ifBlank { userLoginItem.username },
        profileUrl = resolveStorageUrl(userLoginItem.profileUrl),
        token = token
    )
}
