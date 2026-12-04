package org.chevalierlab.my.meeting.main.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import mychevamobile.composeapp.generated.resources.Res
import mychevamobile.composeapp.generated.resources.not_found
import org.chevalierlab.my.core.ui.components.CenteredAppBar
import org.chevalierlab.my.core.ui.components.ChevaPullToRefreshBox
import org.chevalierlab.my.core.ui.components.CustomTextField
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.components.TextFieldType
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.Neutral200
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary500
import org.chevalierlab.my.core.ui.utils.formatDateString
import org.chevalierlab.my.meeting.main.presentation.component.CalendarSkeleton
import org.chevalierlab.my.meeting.main.presentation.component.MeetingCard
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.MeetingsScreen(
    state: MeetingsState,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onEvent: (MeetingEvent) -> Unit,
    onNavigate: (eventId: String) -> Unit,
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    LaunchedEffect(key1 = state.token) {
        if (state.token.isNotBlank()) {
            delay(300)
            onEvent(MeetingEvent.OnLoadSchedule(state.token))
        }
    }

    LaunchedEffect(key1 = state.notificationMessage) {
        if (state.notificationMessage.asString().isNotBlank()) {
            delay(2000)
            onEvent(MeetingEvent.OnClearState)
        }
    }

    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isLoading = false,
        isErrorNotification = state.isRequestFailed
    ) {
        Scaffold(
            modifier = Modifier
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = "schedule"),
                    animatedVisibilityScope = animatedVisibilityScope
                ),
            topBar = {
                CenteredAppBar(
                    title = "Jadwal",
                    scrollBehavior = scrollBehavior,
                    onNavigateBack = { onNavigate("") },
                )
            },
            content = { paddingValues ->
                ChevaPullToRefreshBox(
                    isRefreshing = state.isRefreshing,
                    onRefresh = { onEvent(MeetingEvent.OnRefresh) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = paddingValues.calculateTopPadding()),
                ) {
                    AnimatedContent(
                        targetState = state.meetings.isEmpty() && !state.isLoading,
                        transitionSpec = { fadeIn().togetherWith(fadeOut()) }
                    ) { isEmpty ->
                        if (isEmpty) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState()),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    modifier = Modifier.size(256.dp),
                                    painter = painterResource(Res.drawable.not_found),
                                    contentDescription = "Konten tidak ditemukan."
                                )
                            }
                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(
                                    top = 8.dp,
                                    bottom = paddingValues.calculateBottomPadding() + 16.dp
                                ),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .nestedScroll(scrollBehavior.nestedScrollConnection)
                            ) {
                            item {
                                CustomTextField(
                                    value = state.searchText,
                                    onValueChange = { onEvent(MeetingEvent.OnSearchTextChanged(it)) },
                                    onClearClick = { onEvent(MeetingEvent.OnClearFilter) },
                                    type = TextFieldType.White,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp),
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
                                LazyRow(
                                    contentPadding = PaddingValues(horizontal = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.padding(bottom = 16.dp)
                                ) {
                                    val dates = state.meetings.distinctBy {
                                        it.date
                                    }
                                    item {
                                        (1..5).forEach { _ ->
                                            AnimatedVisibility(
                                                visible = state.isLoading && state.meetings.isEmpty(),
                                                enter = expandHorizontally(),
                                                exit = shrinkHorizontally()
                                            ) {
                                                CalendarSkeleton(modifier = Modifier.padding(end = 16.dp))
                                            }
                                        }
                                    }
                                    items(dates) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = Primary500
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(8.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally
                                            ) {
                                                Text(
                                                    text = formatDateString(
                                                        it.date.substring(0, 10)
                                                    ).substring(0, 2),
                                                    fontWeight = FontWeight.Bold,
                                                    fontFamily = PoppinsFamily(),
                                                    color = Neutral50
                                                )
                                                PoppinsText(
                                                    text = formatDateString(
                                                        it.date.substring(0, 10)
                                                    ).substring(2, 6),
                                                    fontWeight = FontWeight.Normal,
                                                     color = Neutral50,
                                                    fontSize = 16.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            item {
                                repeat(5) {
                                    AnimatedVisibility(
                                        visible = state.isLoading && state.meetings.isEmpty(),
                                        enter = expandVertically(),
                                        exit = shrinkVertically()
                                    ) {
                                        CalendarSkeleton(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                                        )
                                    }
                                }
                            }
                            items(state.meetings) { meeting ->
                                MeetingCard(
                                    modifier = Modifier.padding(
                                        start = 16.dp,
                                        end = 16.dp,
                                        bottom = 16.dp
                                    ),
                                    meeting = meeting,
                                    onClick = { meetingId ->
                                        onNavigate(meetingId)
                                    }
                                )
                            }

                        }
                    }
                }
                }
            }
        )
    }
}
