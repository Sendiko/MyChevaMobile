package org.chevalierlab.my.roadmap.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.roadmap.data.dto.GetRoadMapResponse

class RoadMapDataSourceImpl(
    private val client: HttpClient
): RoadMapDataSource {
    override suspend fun getRoadMap(token: String): Result<GetRoadMapResponse, DataError.Remote> {
        return safeCall<GetRoadMapResponse> {
            client.get("roadmaps?per_page=100") {
                bearerAuth(token)
            }
        }
    }
}
