package com.mycheva.app.forum.replies.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.filled.Textsms
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.chevalierlab.my.core.ui.components.CustomTextField
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.components.TextFieldType
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.forum.main.presentation.ForumUi
import org.chevalierlab.my.forum.replies.presentation.RepliesEvent
import org.chevalierlab.my.forum.replies.presentation.RepliesState
import org.chevalierlab.my.forum.replies.presentation.RepliesUi
import org.chevalierlab.my.forum.replies.presentation.component.PostCard
import org.chevalierlab.my.forum.replies.presentation.component.RepliesCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepliesScreen(
    state: RepliesState,
    onEvent: (RepliesEvent) -> Unit,
    onNavigateBack: () -> Unit,
    forumId: String
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    LaunchedEffect(key1 = state.token) {
        if (state.token.isNotBlank()) {
            onEvent(RepliesEvent.OnLoadData(state.token, forumId))
        }
    }

    LaunchedEffect(key1 = state.isReplyPosted) {
        if (state.isReplyPosted) {
            onEvent(RepliesEvent.OnLoadData(state.token, forumId))
        }
    }

    LaunchedEffect(key1 = state.notificationMessage) {
        if (state.notificationMessage.asString().isNotBlank()) {
            delay(2000)
            onEvent(RepliesEvent.OnClearState)
        }
    }

    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isLoading = state.isLoading,
        isErrorNotification = state.isError
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        PoppinsText(text = "Forum")
                    },
                    scrollBehavior = scrollBehavior,
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "back"
                            )
                        }
                    }
                )
            },
            content = { paddingValues ->
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    LazyColumn(
                        contentPadding = paddingValues,
                        modifier = Modifier
                            .nestedScroll(scrollBehavior.nestedScrollConnection)
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            AnimatedVisibility(
                                visible = state.post != null,
                                enter = fadeIn(),
                                exit = fadeOut()
                            ) {
                                PostCard(forum = ForumUi.fromDomain(state.post!!))
                            }
                        }
                        item {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                CustomTextField(
                                    modifier = Modifier.weight(1f)
                                        .padding(top = 18.dp),
                                    value = state.commentText,
                                    onValueChange = {
                                        onEvent(RepliesEvent.OnRepliesTextChange(it))
                                    },
                                    label = "Berikan komentar anda",
                                    onClearClick = { },
                                    type = TextFieldType.White,
                                    leadingIcon = {
                                        Icon(Icons.Default.Textsms, contentDescription = null)
                                    }
                                )
                                IconButton(
                                    onClick = {
                                        onEvent(
                                            RepliesEvent.OnPostReplies(
                                                state.token,
                                                state.userId,
                                                forumId
                                            )
                                        )
                                    }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.Send,
                                        contentDescription = "send comment"
                                    )
                                }
                            }
                        }
                        item {
                            PoppinsText(
                                text = "Komentar (${state.totalComment})",
                                modifier = Modifier.padding(horizontal = 16.dp),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                        items(state.replies) {
                            RepliesCard(
                                comment = RepliesUi.fromDomain(it),
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                }
            }
        )
    }
}