package org.chevalierlab.my.dashboard.presentation

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Announcement
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import mychevamobile.composeapp.generated.resources.Res
import mychevamobile.composeapp.generated.resources.chevalier_logo
import org.chevalierlab.my.core.navigation.*
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.*
import org.chevalierlab.my.dashboard.presentation.components.EmptyMeetingCard
import org.chevalierlab.my.dashboard.presentation.components.MenuCard
import org.chevalierlab.my.meeting.main.presentation.component.MeetingCard
import org.jetbrains.compose.resources.painterResource
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalSharedTransitionApi::class, ExperimentalTime::class)
@Composable
fun SharedTransitionScope.DashboardScreen(
    state: DashboardState,
    onEvent: (DashboardEvent) -> Unit,
    onNavigate: (route: Any) -> Unit,
    animatedContentScope: AnimatedContentScope,
) {
    val topAppBarScrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val currentInstant = Clock.System.now()
    val currentLocalDateTime = currentInstant.toLocalDateTime(TimeZone.currentSystemDefault())
    val currentHour = currentLocalDateTime.hour

    val greeting: String = when (currentHour) {
        in 0..11 -> "Selamat pagi,"
        in 12..17 -> "Selamat siang,"
        else -> "Selamat malam,"
    }

    LaunchedEffect(key1 = state.userId) {
        if (state.userId.isNotBlank()) {
            delay(300)
            onEvent(DashboardEvent.GetUserData(state.token, state.userId))
        }
    }

    LaunchedEffect(key1 = state.divisionId) {
        if (state.divisionId.isNotBlank())
            onEvent(DashboardEvent.GetEventData(state.token))
    }

    LaunchedEffect(key1 = state.notificationMessage) {
        if (state.notificationMessage.asString().isNotBlank()) {
            delay(2000)
            onEvent(DashboardEvent.OnClearState)
        }
    }

    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isErrorNotification = state.isRequestFailed
    ) {
        Scaffold(
            containerColor = Primary500,
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    scrollBehavior = topAppBarScrollBehavior,
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Primary500,
                        titleContentColor = Neutral50
                    ),
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Image(
                                painter = painterResource(resource = Res.drawable.chevalier_logo),
                                contentDescription = "logo",
                                modifier = Modifier
                                    .size(36.dp)
                            )
                            Text(
                                text = "MyCheva",
                                fontFamily = PoppinsFamily(),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    },
                )
            },
        ) {
            Column(
                Modifier.padding(top = it.calculateTopPadding())
            ) {
                Row(
                    modifier = Modifier
                        .padding(
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 16.dp
                        )
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = greeting,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 18.sp,
                            fontFamily = PoppinsFamily(),
                            color = Neutral50
                        )
                        AnimatedContent(
                            targetState = state.isLoading,
                            label = "",
                            transitionSpec = {
                                fadeIn().togetherWith(fadeOut())
                            }
                        ) { isLoading ->
                            when (isLoading) {
                                false ->
                                    Text(
                                        text = state.name,
                                        fontSize = 24.sp,
                                        fontFamily = PoppinsFamily(),
                                        color = Neutral50
                                    )

                                true ->
                                    Box(
                                        modifier = Modifier
                                            .size(width = 136.dp, height = 32.dp)
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(Neutral400)
                                    )
                            }
                        }
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(onClick = { onNavigate(AnnouncementScreen) }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Announcement,
                                contentDescription = "announcement",
                                tint = Neutral50
                            )
                        }
                        IconButton(
                            onClick = { onNavigate(ProfileScreen) },
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Neutral50,
                                contentColor = Neutral900
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Person,
                                contentDescription = "profile",
                            )
                        }
                    }
                }
                Surface(
                    modifier = Modifier.background(Primary500)
                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                        .fillMaxSize()
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .nestedScroll(topAppBarScrollBehavior.nestedScrollConnection),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Text(
                                text = "Acara minggu ini",
                                fontWeight = FontWeight.Bold,
                                fontFamily = PoppinsFamily()
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            AnimatedContent(
                                targetState = state.isLoading,
                                label = "",
                                transitionSpec = {
                                    fadeIn().togetherWith(fadeOut())
                                },
                            ) { isLoading ->
                                when (isLoading) {
                                    false -> {
                                        if (state.latestEvent != null) {
                                            MeetingCard(
                                                modifier = Modifier.fillMaxWidth(),
                                                meeting = state.latestEvent,
                                                onClick = { eventId ->
                                                    onNavigate(DetailSchedule(eventId))
                                                }
                                            )
                                        }
                                        if (state.latestEvent == null && !state.isLoading)
                                            EmptyMeetingCard(modifier = Modifier.fillMaxWidth())
                                    }

                                    true ->
                                        Box(
                                            modifier = Modifier
                                                .height(128.dp)
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(Neutral400)
                                        )
                                }
                            }
                        }
                        item {
                            Text(
                                text = "Menu",
                                fontWeight = FontWeight.Bold,
                                fontFamily = PoppinsFamily()
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                MenuCard(
                                    modifier = Modifier
                                        .weight(1f)
                                        .sharedBounds(
                                            sharedContentState = rememberSharedContentState(key = "presensi"),
                                            animatedVisibilityScope = animatedContentScope
                                        ),
                                    icon = Icons.Rounded.QrCode,
                                    label = "Presensi QR",
                                    enabled = !state.isLoading,
                                    onClick = { onNavigate(AttendanceScreen) }
                                )
                                MenuCard(
                                    modifier = Modifier
                                        .weight(1f)
                                        .sharedBounds(
                                            sharedContentState = rememberSharedContentState(key = "roadmap"),
                                            animatedVisibilityScope = animatedContentScope
                                        ),
                                    icon = Icons.Rounded.Map,
                                    label = "Roadmap",
                                    enabled = !state.isLoading,
                                    onClick = { onNavigate(RoadmapScreen(state.divisionId)) }
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                MenuCard(
                                    modifier = Modifier
                                        .weight(1f)
                                        .sharedBounds(
                                            sharedContentState = rememberSharedContentState(key = "schedule"),
                                            animatedVisibilityScope = animatedContentScope
                                        ),
                                    icon = Icons.Rounded.CalendarMonth,
                                    label = "Jadwal",
                                    enabled = !state.isLoading,
                                    onClick = {
                                        onNavigate(ScheduleScreen)
                                    }
                                )
                                MenuCard(
                                    modifier = Modifier
                                        .weight(1f)
                                        .sharedBounds(
                                            sharedContentState = rememberSharedContentState(key = "forum"),
                                            animatedVisibilityScope = animatedContentScope,
                                        ),
                                    icon = Icons.Rounded.Forum,
                                    label = "Forum",
                                    enabled = !state.isLoading,
                                    onClick = {
                                        onNavigate(ForumScreen)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}