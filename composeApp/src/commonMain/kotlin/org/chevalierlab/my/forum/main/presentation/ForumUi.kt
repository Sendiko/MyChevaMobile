package org.chevalierlab.my.forum.main.presentation

import org.chevalierlab.my.forum.core.domain.Forum
import org.chevalierlab.my.forum.core.domain.Role
import org.chevalierlab.my.forum.core.domain.UserWithRole

data class ForumUi(
    val id: String,
    val profileUrl: String,
    val username: String,
    val time: String,
    val content: String,
    val comment: String,
    val role: String,
) {
    fun toDomain(): Forum {
        return Forum(
            id = id,
            profileUrl = profileUrl,
            user = UserWithRole(
                name = username,
                profileUrl = profileUrl,
                role = Role(
                    id = 0,
                    name = role
                )
            ),
            time = time,
            content = content,
            comment = comment,
        )
    }
    companion object {
        fun fromDomain(forum: Forum): ForumUi {
            return ForumUi(
                id = forum.id,
                profileUrl = forum.user.profileUrl,
                username = forum.user.name,
                time = forum.time,
                content = forum.content,
                comment = forum.comment,
                role = forum.user.role.name
            )
        }
    }
}
