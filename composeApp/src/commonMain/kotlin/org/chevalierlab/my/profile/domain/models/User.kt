package org.chevalierlab.my.profile.domain.models

data class User(
    val id: Int,
    val name: String,
    val profileUrl: String,
    val data: UserData
)
