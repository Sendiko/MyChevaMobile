package org.chevalierlab.my.auth.login.domain.models

data class UserWithToken(
    val id: Int,
    val name: String,
    val profileUrl: String,
    val token: String,
)