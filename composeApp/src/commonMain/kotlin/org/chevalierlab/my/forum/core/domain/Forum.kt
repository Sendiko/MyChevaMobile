package org.chevalierlab.my.forum.core.domain

import org.chevalierlab.my.forum.main.domain.models.UserOnly

data class Forum(
    val id: String,
    val profileUrl: String,
    val user: UserOnly,
    val time: String,
    val content: String,
    val comment: String,
)
