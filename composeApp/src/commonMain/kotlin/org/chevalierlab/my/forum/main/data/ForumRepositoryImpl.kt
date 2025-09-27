package org.chevalierlab.my.forum.main.data

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.forum.core.data.datasource.ForumDataSource
import org.chevalierlab.my.forum.core.data.dto.toDomain
import org.chevalierlab.my.forum.core.domain.Forum
import org.chevalierlab.my.forum.main.domain.ForumRepository

class ForumRepositoryImpl(
    private val dataSource: ForumDataSource,
    private val appPreferences: AppPreferences,
) : ForumRepository {

    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override suspend fun getForums(token: String): Result<List<Forum>, DataError.Remote> {
        return when (val response = dataSource.getForums(token)) {
            is Result.Success -> {
                Result.Success(response.data.forumItems.map { it.toDomain() })
            }

            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }

}