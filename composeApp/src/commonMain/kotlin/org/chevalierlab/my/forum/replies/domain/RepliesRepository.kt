package org.chevalierlab.my.forum.replies.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface RepliesRepository {

    fun getToken(): Flow<String>

    fun getUserId(): Flow<String>

    suspend fun loadData(
        token: String,
        forumId: String,
    ): Result<ForumWithReplies, DataError.Remote>

    suspend fun postReply(
        token: String,
        userId: String,
        forumId: String,
        content: String
    ): Result<String, DataError.Remote>

}