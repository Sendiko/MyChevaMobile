package org.chevalierlab.my.roadmap.data.datasource

import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.roadmap.data.dto.GetRoadMapResponse

interface RoadMapDataSource {

    suspend fun getRoadMap(
        token: String,
    ): Result<GetRoadMapResponse, DataError.Remote>

}