package org.chevalierlab.my.roadmap.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.roadmap.domain.models.RoadMap

interface RoadMapRepository {

    fun getToken(): Flow<String>

    suspend fun getRoadMaps(token: String): Result<List<RoadMap>, DataError.Remote>

}