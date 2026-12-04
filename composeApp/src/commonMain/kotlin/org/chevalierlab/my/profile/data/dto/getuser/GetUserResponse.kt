package org.chevalierlab.my.profile.data.dto.getuser

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetUserResponse(

    @SerialName("data")
    val user: UserItem,
)
