package org.chevalierlab.my.forum.core.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.main.data.dto.UserDatumOnly
import org.chevalierlab.my.forum.main.data.dto.UserItemWithDataOnly

@Serializable
data class UserItemWithData(

    @SerialName("profileUrl")
    val profileUrl: String,

    @SerialName("password")
    val password: String,

    @SerialName("name")
    val name: String,

    @SerialName("id")
    val id: Int,

    @SerialName("UserDatum")
    val userData: UserDatumOnly
)

fun UserItemWithData.toDomain(): UserItemWithDataOnly {
    return UserItemWithDataOnly(
        name = name,
        profileUrl = profileUrl,
        password = password,
        id = id,
        userData = userData,
    )
}
