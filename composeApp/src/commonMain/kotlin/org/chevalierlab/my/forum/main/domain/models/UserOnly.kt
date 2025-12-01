package org.chevalierlab.my.forum.main.domain.models

data class UserOnly(
    val id: Int,
    val name: String,
    val profileUrl: String,
    val data: UserDataOnly
)