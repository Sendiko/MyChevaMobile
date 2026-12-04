package org.chevalierlab.my.meeting.main.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import mychevamobile.composeapp.generated.resources.Res
import mychevamobile.composeapp.generated.resources.not_found
import org.chevalierlab.my.core.ui.components.CardSkeleton
import org.chevalierlab.my.core.ui.components.CenteredAppBar
import org.chevalierlab.my.core.ui.components.ChevaPullToRefreshBox
import org.chevalierlab.my.core.ui.components.CustomTextField
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.ChevaMotion
import org.chevalierlab.my.core.ui.theme.ChevaShapes
import org.chevalierlab.my.core.ui.theme.ChevaSpacing
import org.chevalierlab.my.core.ui.theme.MyChevaTheme
import org.chevalierlab.my.core.ui.utils.formatShortIndonesianWeekdayAndDay
import org.chevalierlab.my.dashboard.presentation.components.WeeklyEventCard
import org.chevalierlab.my.meeting.main.presentation.component.CalendarSkeleton
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Clock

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
                    Column(modifier = Modifier.fillMaxSize()) {
                        CustomTextField(
                            value = state.searchText,
                            onValueChange = { onEvent(MeetingEvent.OnSearchTextChanged(it)) },
                            onClearClick = { onEvent(MeetingEvent.OnClearFilter) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
                            label = "Cari..",
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = "cari"
                                )
                            }
                        )
                        AnimatedContent(
                            targetState = state.meetings.isEmpty() && !state.isLoading,
                            transitionSpec = { fadeIn().togetherWith(fadeOut()) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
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
                                    verticalArrangement = Arrangement.spacedBy(16.dp),
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .nestedScroll(scrollBehavior.nestedScrollConnection)
                                ) {
                            item {
                                val dates = state.meetings.distinctBy { it.date.take(10) }
                                var selectedDate by remember(dates) {
                                    mutableStateOf(dates.firstOrNull()?.date?.take(10))
                                }
                                LazyRow(
                                    contentPadding = PaddingValues(horizontal = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    if (state.isLoading && state.meetings.isEmpty()) {
                                        items(5) {
                                            CalendarSkeleton()
                                        }
                                    }
                                    items(dates) { meeting ->
                                        val dateKey = meeting.date.take(10)
                                        val isSelected = selectedDate == dateKey
                                        val (weekday, day) = formatShortIndonesianWeekdayAndDay(dateKey)
                                        val containerColor by animateColorAsState(
                                            targetValue = if (isSelected) {
                                                MaterialTheme.colorScheme.primary
                                            } else {
                                                MaterialTheme.colorScheme.surfaceContainerLow
                                            },
                                            animationSpec = ChevaMotion.stateChangeSpec(),
                                            label = "DateChipContainer",
                                        )
                                        val weekdayColor by animateColorAsState(
                                            targetValue = if (isSelected) {
                                                MaterialTheme.colorScheme.onPrimary
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                            animationSpec = ChevaMotion.stateChangeSpec(),
                                            label = "DateChipWeekday",
                                        )
                                        val dayColor by animateColorAsState(
                                            targetValue = if (isSelected) {
                                                MaterialTheme.colorScheme.onPrimary
                                            } else {
                                                MaterialTheme.colorScheme.onSurface
                                            },
                                            animationSpec = ChevaMotion.stateChangeSpec(),
                                            label = "DateChipDay",
                                        )

                                        Surface(
                                            onClick = { selectedDate = dateKey },
                                            shape = ChevaShapes.Lg,
                                            color = containerColor,
                                            modifier = Modifier.widthIn(min = 52.dp),
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(
                                                    horizontal = ChevaSpacing.gutterMd,
                                                    vertical = ChevaSpacing.gutterMd,
                                                ),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.spacedBy(2.dp),
                                            ) {
                                                Text(
                                                    text = weekday,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = weekdayColor,
                                                )
                                                Text(
                                                    text = day,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = dayColor,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            if (state.isLoading && state.meetings.isEmpty()) {
                                items(4) {
                                    CardSkeleton(
                                        shape = ChevaShapes.Lg,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp)
                                            .height(118.dp),
                                    )
                                }
                            } else {
                                val partitioned = partitionMeetingsByTime(state.meetings)

                                if (partitioned.upcoming.isNotEmpty()) {
                                    item(key = "header_upcoming") {
                                        Text(
                                            text = "Mendatang",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(horizontal = 16.dp),
                                        )
                                    }
                                    items(
                                        items = partitioned.upcoming,
                                        key = { "upcoming_${it.id}" },
                                    ) { meeting ->
                                        WeeklyEventCard(
                                            meeting = meeting,
                                            width = null,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 16.dp),
                                            onClick = { meetingId ->
                                                onNavigate(meetingId)
                                            },
                                        )
                                    }
                                }

                                if (partitioned.past.isNotEmpty()) {
                                    item(key = "header_past") {
                                        Text(
                                            text = "Selesai",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(
                                                start = 16.dp,
                                                end = 16.dp,
                                                top = if (partitioned.upcoming.isNotEmpty()) 4.dp else 0.dp,
                                            ),
                                        )
                                    }
                                    items(
                                        items = partitioned.past,
                                        key = { "past_${it.id}" },
                                    ) { meeting ->
                                        WeeklyEventCard(
                                            meeting = meeting,
                                            width = null,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 16.dp),
                                            onClick = { meetingId ->
                                                onNavigate(meetingId)
                                            },
                                        )
                                    }
                                }
                            }

                                }
                            }
                        }
                    }
                }
            }
        )
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview
@Composable
private fun MeetingsScreenPrev() {
    MyChevaTheme {
        SharedTransitionLayout {
            AnimatedContent(targetState = Unit, label = "MeetingsPreview") {
                MeetingsScreen(
                    state = MeetingsState(
                        isLoading = false,
                        meetings = listOf(
                            MeetingUi(
                                id = "1",
                                name = "First Meet Study Group",
                                date = "2026-12-01",
                                time = "18:30",
                                type = "onsite",
                                place = "Lab Chevalier TULT Lt. 6",
                                description = "Pengenalan kurikulum study group.",
                            ),
                            MeetingUi(
                                id = "2",
                                name = "Weekly Sync & Code Review",
                                date = "2026-12-05",
                                time = "20:00",
                                type = "online",
                                place = "Google Meet",
                                description = "Review progres mingguan.",
                            ),
                            MeetingUi(
                                id = "3",
                                name = "Workshop Compose Multiplatform",
                                date = "2026-12-10",
                                time = "19:00",
                                type = "onsite",
                                place = "Lab Chevalier TULT Lt. 6",
                                description = "Implementasi UI dengan Compose.",
                            ),
                        ),
                    ),
                    animatedVisibilityScope = this,
                    onEvent = {},
                    onNavigate = {},
                )
            }
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview
@Composable
private fun MeetingsScreenLoadingPrev() {
    MyChevaTheme {
        SharedTransitionLayout {
            AnimatedContent(targetState = Unit, label = "MeetingsLoadingPreview") {
                MeetingsScreen(
                    state = MeetingsState(
                        isLoading = true,
                        meetings = emptyList(),
                    ),
                    animatedVisibilityScope = this,
                    onEvent = {},
                    onNavigate = {},
                )
            }
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview
@Composable
private fun MeetingsScreenEmptyPrev() {
    MyChevaTheme {
        SharedTransitionLayout {
            AnimatedContent(targetState = Unit, label = "MeetingsEmptyPreview") {
                MeetingsScreen(
                    state = MeetingsState(
                        isLoading = false,
                        meetings = emptyList(),
                    ),
                    animatedVisibilityScope = this,
                    onEvent = {},
                    onNavigate = {},
                )
            }
        }
    }
}

internal data class PartitionedMeetings(
    val upcoming: List<MeetingUi>,
    val past: List<MeetingUi>,
)

internal fun partitionMeetingsByTime(
    meetings: List<MeetingUi>,
    now: LocalDateTime = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()),
): PartitionedMeetings {
    val upcoming = mutableListOf<MeetingUi>()
    val past = mutableListOf<MeetingUi>()

    meetings.forEach { meeting ->
        val meetingDateTime = parseMeetingDateTime(meeting.date, meeting.time)
        if (meetingDateTime != null && meetingDateTime < now) {
            past.add(meeting)
        } else {
            upcoming.add(meeting)
        }
    }

    return PartitionedMeetings(
        upcoming = upcoming.sortedBy { parseMeetingDateTime(it.date, it.time) },
        past = past.sortedByDescending { parseMeetingDateTime(it.date, it.time) },
    )
}

private fun parseMeetingDateTime(date: String, time: String): LocalDateTime? {
    val parsedDate = try {
        LocalDate.parse(date.take(10))
    } catch (_: Exception) {
        return null
    }
    val normalizedTime = time.trim().replace('.', ':')
    val parsedTime = try {
        LocalTime.parse(normalizedTime)
    } catch (_: Exception) {
        try {
            LocalTime.parse(normalizedTime.take(5))
        } catch (_: Exception) {
            LocalTime(23, 59)
        }
    }
    return LocalDateTime(parsedDate, parsedTime)
}
