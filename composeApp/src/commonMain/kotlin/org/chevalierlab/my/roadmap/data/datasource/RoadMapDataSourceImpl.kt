package org.chevalierlab.my.roadmap.data.datasource

import io.ktor.client.HttpClient
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import org.chevalierlab.my.core.network.LIVE_SERVER
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.roadmap.data.dto.GetRoadMapResponse

class RoadMapDataSourceImpl(
    private val client: HttpClient
): RoadMapDataSource {
    override suspend fun getRoadMap(token: String): Result<GetRoadMapResponse, DataError.Remote> {
        return safeCall<GetRoadMapResponse> {
            client.get("$LIVE_SERVER/roadmap") {
                bearerAuth(token)
            }
        }
    }
}