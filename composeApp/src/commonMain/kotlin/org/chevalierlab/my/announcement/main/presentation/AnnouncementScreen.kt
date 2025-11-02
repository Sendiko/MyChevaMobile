package org.chevalierlab.my.announcement.main.presentation

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import mychevamobile.composeapp.generated.resources.Res
import mychevamobile.composeapp.generated.resources.empty
import org.chevalierlab.my.announcement.main.presentation.component.AnnouncementCard
import org.chevalierlab.my.core.ui.components.CardSkeleton
import org.chevalierlab.my.core.ui.components.CenteredAppBar
import org.chevalierlab.my.core.ui.components.CustomTextField
import org.chevalierlab.my.core.ui.components.TextFieldType
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.AnnouncementScreen(
    state: org.chevalierlab.my.announcement.main.presentation.AnnouncementState,
    onEvent: (org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent) -> Unit,
    onNavigate: (destination: Any?) -> Unit,
    animatedContentScope: AnimatedContentScope
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    LaunchedEffect(key1 = state.token) {
        if (state.token.isNotBlank()) {
            delay(300)
            onEvent(_root_ide_package_.org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent.OnLoadAnnouncements(state.token))
        }
    }

    LaunchedEffect(key1 = state.notificationMessage) {
        if (state.notificationMessage.asString().isNotBlank()) {
            delay(2000)
            onEvent(_root_ide_package_.org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent.OnClearState)
        }
    }


    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isLoading = false,
        isErrorNotification = state.isRequestError
    ) {
        Scaffold(
            modifier = Modifier
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = "announcement"),
                    animatedVisibilityScope = animatedContentScope
                ),
            topBar = {
                CenteredAppBar(
                    title = "Announcements",
                    actions = {
                        IconButton(
                            onClick = { }
                        ) {
                            Icon(Icons.Rounded.Bookmark, contentDescription = null)
                        }
                    },
                    onNavigateBack = { onNavigate(null) },
                    scrollBehavior = scrollBehavior
                )
            },
            content = { paddingValues ->
                LazyColumn(
                    contentPadding = paddingValues,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
                ) {
                    item {
                        CustomTextField(
                            value = "",
                            onValueChange = { },
                            onClearClick = { },
                            type = TextFieldType.White,
                            modifier = Modifier
                                .fillMaxWidth().padding(horizontal = 16.dp),
                            label = "Cari..",
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = "cari"
                                )
                            }
                        )
                    }
                    item {
                        AnimatedVisibility(!state.isLoading && state.announcements.isEmpty()) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    modifier = Modifier.size(256.dp),
                                    painter = painterResource(resource = Res.drawable.empty),
                                    contentDescription = "Konten tidak ditemukan."
                                )
                            }
                        }
                    }
                    items(state.announcements) { announcement ->
                        _root_ide_package_.org.chevalierlab.my.announcement.main.presentation.component.AnnouncementCard(
                            announcement = announcement,
                            onAddBookMark = {
                                onEvent(
                                    _root_ide_package_.org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent.OnAddBookmark(
                                        announcement.toDomain()
                                    )
                                )
                            },
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                    item {
                        (1..5).forEach { _ ->
                            AnimatedVisibility(
                                visible = state.isLoading && state.announcements.isEmpty(),
                                enter = expandVertically(),
                                exit = shrinkVertically()
                            ) {
                                CardSkeleton(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                                )
                            }
                        }
                    }
                }
            }
        )
    }
}