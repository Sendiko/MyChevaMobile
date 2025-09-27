package org.chevalierlab.my.forum.core.data.datasource

import com.mycheva.app.forum.replies.data.dto.PostReplyRequest
import io.ktor.client.HttpClient
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.chevalierlab.my.core.network.LIVE_SERVER
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.forum.add.data.dto.ForumPostRequest
import org.chevalierlab.my.forum.add.data.dto.ForumPostResponse
import org.chevalierlab.my.forum.main.data.dto.GetForumsResponse
import org.chevalierlab.my.forum.replies.data.dto.GetForumResponse
import org.chevalierlab.my.forum.replies.data.dto.PostReplyResponse

class ForumDataSourceImpl(
    private val client: HttpClient
) : ForumDataSource {
    override suspend fun getForums(token: String): Result<GetForumsResponse, DataError.Remote> {
        return safeCall<GetForumsResponse> {
            client.get("$LIVE_SERVER/forum") {
                bearerAuth(token)
            }
        }
    }

    override suspend fun postForum(
        token: String,
        request: ForumPostRequest
    ): Result<ForumPostResponse, DataError.Remote> {
        return safeCall<ForumPostResponse> {
            client.post("$LIVE_SERVER/forum") {
                bearerAuth(token)
                setBody(request)
            }
        }
    }

    override suspend fun getForum(
        token: String,
        forumId: String
    ): Result<GetForumResponse, DataError.Remote> {
        return safeCall<GetForumResponse> {
            client.get("$LIVE_SERVER/forum/$forumId") {
                bearerAuth(token)
            }
        }
    }

    override suspend fun postReply(
        token: String,
        request: PostReplyRequest
    ): Result<PostReplyResponse, DataError.Remote> {
        return safeCall<PostReplyResponse> {
            client.post("$LIVE_SERVER/replies") {
                bearerAuth(token)
                setBody(request)
            }
        }
    }
}