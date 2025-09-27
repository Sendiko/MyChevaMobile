package org.chevalierlab.my.forum.main.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.forum.core.domain.Forum

interface ForumRepository {

    fun getToken(): Flow<String>

    suspend fun getForums(token: String): Result<List<Forum>, DataError.Remote>

}