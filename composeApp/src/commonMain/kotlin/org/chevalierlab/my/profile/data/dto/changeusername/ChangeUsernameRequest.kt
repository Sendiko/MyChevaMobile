package org.chevalierlab.my.profile.data.dto.changeusername

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChangeUsernameRequest(

    @SerialName("username")
    val name: String,

    @SerialName("full_name")
    val fullName: String,

    @SerialName("email")
    val email: String,

    @SerialName("nim")
    val nim: String? = null,

    @SerialName("faculty")
    val faculty: String? = null,

    @SerialName("major")
    val major: String? = null,

    @SerialName("division_id")
    val divisionId: Int? = null,
)
