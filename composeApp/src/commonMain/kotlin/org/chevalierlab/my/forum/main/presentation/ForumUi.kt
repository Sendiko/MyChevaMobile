package org.chevalierlab.my.forum.main.presentation

import org.chevalierlab.my.forum.core.domain.Forum
import org.chevalierlab.my.forum.main.domain.models.UserOnly

data class ForumUi(
    val id: String,
    val profileUrl: String,
    val username: String,
    val time: String,
    val content: String,
    val comment: String,
    val data: UserOnly
) {
    fun toDomain(): Forum {
        return Forum(
            id = id,
            profileUrl = profileUrl,
            user = UserOnly(
                name = username,
                profileUrl = profileUrl,
                id = data.id,
                data = data.data,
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
                data = forum.user
            )
        }
    }
}
