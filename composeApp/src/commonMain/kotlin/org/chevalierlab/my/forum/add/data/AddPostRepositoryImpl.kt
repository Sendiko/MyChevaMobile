package org.chevalierlab.my.forum.add.data

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.forum.add.data.dto.ForumPostRequest
import org.chevalierlab.my.forum.add.domain.AddPostRepository
import org.chevalierlab.my.forum.core.data.datasource.ForumDataSource

class AddPostRepositoryImpl(
    private val dataSource: ForumDataSource,
    private val appPreferences: AppPreferences
) : AddPostRepository {
    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override fun getUserId(): Flow<String> {
        return appPreferences.getUserId()
    }

    override suspend fun postForum(
        token: String,
        userId: String,
        content: String,
    ): Result<String, DataError.Remote> {
        val request = ForumPostRequest(userId.toInt(), content)
        return when (val response = dataSource.postForum(token, request)) {
            is Result.Success -> Result.Success(response.data.message)
            is Result.Error -> Result.Error(response.error)
        }
    }

}