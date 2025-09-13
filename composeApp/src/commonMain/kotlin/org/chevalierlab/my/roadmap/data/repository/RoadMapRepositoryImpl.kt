package org.chevalierlab.my.roadmap.data.repository

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.roadmap.data.datasource.RoadMapDataSource
import org.chevalierlab.my.roadmap.data.dto.toDomain
import org.chevalierlab.my.roadmap.domain.RoadMapRepository
import org.chevalierlab.my.roadmap.domain.models.RoadMap

class RoadMapRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val client: RoadMapDataSource,
) : RoadMapRepository {

    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override suspend fun getRoadMaps(token: String): Result<List<RoadMap>, DataError.Remote> {
        return when (val response = client.getRoadMap(token)) {
            is Result.Success -> {
                Result.Success(response.data.roadmaps.map { it.toDomain() })
            }

            is Result.Error -> {
                Result.Error(response.error)
            }

        }
    }

}