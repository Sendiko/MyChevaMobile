package org.chevalierlab.my.forum.replies.data

import com.mycheva.app.forum.replies.data.dto.PostReplyRequest
import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.forum.core.data.datasource.ForumDataSource
import org.chevalierlab.my.forum.core.data.dto.toDomain
import org.chevalierlab.my.forum.replies.domain.ForumWithReplies
import org.chevalierlab.my.forum.replies.domain.RepliesRepository

class RepliesRepositoryImpl(
    private val dataSource: ForumDataSource,
    private val appPreferences: AppPreferences
): RepliesRepository {

    override fun getToken(): Flow<String> = appPreferences.getToken()

    override fun getUserId(): Flow<String> = appPreferences.getUserId()

    override suspend fun loadData(
        token: String,
        forumId: String,
    ): Result<ForumWithReplies, DataError.Remote> {
        return when (val response = dataSource.getForum(token, forumId)) {
            is Result.Error -> Result.Error(response.error)
            is Result.Success -> {
                val repliesList = response.data.replies.data.ifEmpty { response.data.forumItems.replies }
                Result.Success(
                    ForumWithReplies(
                        forum = response.data.forumItems.toDomain(),
                        replies = repliesList.map { it.toDomain() }
                    )
                )
            }
        }
    }

    override suspend fun postReply(
        token: String,
        userId: String,
        forumId: String,
        content: String,
    ): Result<String, DataError.Remote> {
        val request = PostReplyRequest(content = content)
        return when (val response = dataSource.postReply(token, forumId, request)) {
            is Result.Error -> Result.Error(response.error)
            is Result.Success -> Result.Success(response.data.message)
        }
    }
}
