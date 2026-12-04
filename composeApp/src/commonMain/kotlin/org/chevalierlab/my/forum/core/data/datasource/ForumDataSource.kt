package org.chevalierlab.my.forum.core.data.datasource

import com.mycheva.app.forum.replies.data.dto.PostReplyRequest
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.forum.add.data.dto.ForumPostRequest
import org.chevalierlab.my.forum.add.data.dto.ForumPostResponse
import org.chevalierlab.my.forum.main.data.dto.GetForumsResponse
import org.chevalierlab.my.forum.replies.data.dto.GetForumResponse
import org.chevalierlab.my.forum.replies.data.dto.PostReplyResponse

interface ForumDataSource {
    suspend fun getForums(
        token: String,
    ): Result<GetForumsResponse, DataError.Remote>

    suspend fun postForum(
        token: String,
        request: ForumPostRequest
    ): Result<ForumPostResponse, DataError.Remote>

    suspend fun getForum(
        token: String,
        forumId: String
    ): Result<GetForumResponse, DataError.Remote>

    suspend fun postReply(
        token: String,
        forumId: String,
        request: PostReplyRequest
    ): Result<PostReplyResponse, DataError.Remote>
}
