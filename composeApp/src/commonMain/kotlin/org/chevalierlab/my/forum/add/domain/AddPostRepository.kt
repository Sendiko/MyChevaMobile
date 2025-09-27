package org.chevalierlab.my.forum.add.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AddPostRepository {

    fun getToken(): Flow<String>

    fun getUserId(): Flow<String>

    suspend fun postForum(token: String, userId: String, content: String): Result<String, DataError.Remote>

}