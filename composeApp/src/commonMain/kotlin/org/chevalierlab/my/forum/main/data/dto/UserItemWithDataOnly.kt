package org.chevalierlab.my.forum.main.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.forum.main.domain.models.UserOnly

@Serializable
data class UserItemWithDataOnly(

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

fun UserItemWithDataOnly.toDomain(): UserOnly {
    return UserOnly(
        id = id,
        name = name,
        profileUrl = profileUrl,
        data = userData.toDomain()
    )
}