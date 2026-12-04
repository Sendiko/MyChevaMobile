package org.chevalierlab.my.auth.login.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(

    @SerialName("username")
    val name: String,

    @SerialName("password")
    val password: String,

    @SerialName("device_name")
    val deviceName: String? = null,

    @SerialName("fcm_token")
    val fcmToken: String? = null,
)
