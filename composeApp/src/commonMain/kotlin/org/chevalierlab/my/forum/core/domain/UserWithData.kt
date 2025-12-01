package org.chevalierlab.my.forum.core.domain

import org.chevalierlab.my.profile.domain.models.UserData

data class UserWithData(
    val name: String,
    val profileUrl: String,
    val data: UserData
)
