package org.chevalierlab.my.profile.domain.models

data class UserData(
    val fullName: String,
    val nim: String,
    val email: String,
    val major: String,
    val faculty: String,
    val division: Division
)
