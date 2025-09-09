package org.chevalierlab.my.meeting.detail.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.core.ui.components.LargeTopBar
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary300
import org.chevalierlab.my.core.ui.utils.formatDateString
import org.chevalierlab.my.meeting.detail.domain.isValidUrl
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class, ExperimentalSharedTransitionApi::class)
@Composable
fun DetailMeetingScreen(
    state: DetailMeetingState,
    meetingId: String,
    onEvent: (DetailMeetingEvent) -> Unit,
    onNavigateBack: () -> Unit
) {

    LaunchedEffect(key1 = meetingId, key2 = state.token) {
        if (meetingId.isNotBlank() && state.token.isNotBlank()) {
            onEvent(DetailMeetingEvent.OnLoadSchedule(state.token, meetingId))
        }
    }

    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isLoading = state.isLoading,
        isErrorNotification = state.isRequestFailed
    ) {
        Scaffold(
            topBar = {
                LargeTopBar(
                    title = (state.meeting?.name ?: ""),
                    navigationIcon = Icons.AutoMirrored.Rounded.ArrowBack,
                    navigationAction = { onNavigateBack() }
                )
            },
            content = { paddingValues ->
                val padding = PaddingValues(
                    top = paddingValues.calculateTopPadding() + 16.dp,
                    end = 16.dp,
                    start = 16.dp
                )
                LazyColumn(
                    contentPadding = padding,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        AnimatedVisibility(
                            visible = state.meeting != null,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                DateSection(
                                    modifier = Modifier.weight(1f),
                                    date = state.meeting!!.date.substring(0, 10),
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                LocationSection(
                                    modifier = Modifier.weight(1f),
                                    type = state.meeting.type.uppercase(),
                                )
                            }
                        }
                    }
                    item {
                        AnimatedVisibility(
                            visible = state.meeting != null,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                TimeSection(
                                    modifier = Modifier.fillMaxWidth(1/2f),
                                    time = state.meeting!!.time,
                                )
                            }
                        }
                    }
                    item {
                        AnimatedVisibility(
                            visible = state.meeting != null,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            DescriptionSection(
                                description = state.meeting!!.place
                            )
                        }
                    }
                    item {
                        AnimatedVisibility(
                            visible = state.meeting != null,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            DetailSection(
                                details = state.meeting!!.place,
                                type = state.meeting.type
                            )
                        }
                    }
                }
            }
        )
    }
}

@Composable
fun DescriptionSection(
    description: String,
) {
    Column {
        Text(
            text = "Tentang",
            fontWeight = FontWeight.Bold,
            fontFamily = PoppinsFamily()
        )
        Text(
            text = description,
            fontSize = 16.sp,
            fontFamily = PoppinsFamily()
        )
    }
}

@Composable
fun DetailSection(
    details: String,
    type: String
) {
    val uriHandler = LocalUriHandler.current
    Column {
        Text(
            text = "Detail lainnya",
            fontWeight = FontWeight.Bold,
            fontFamily = PoppinsFamily()
        )
        Text(
            text = details,
            fontSize = 16.sp,
            fontFamily = PoppinsFamily(),
            modifier = Modifier.clickable {
                if (type == "online" && isValidUrl(details))
                    uriHandler.openUri(details)
            }
        )
    }
}

@Composable
fun LocationSection(
    type: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = Primary300
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = "Pelaksanaan",
                fontSize = 14.sp,
                fontFamily = PoppinsFamily(),
                color = Neutral900,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = type,
                fontSize = 14.sp,
                fontFamily = PoppinsFamily(),
                color = Neutral900
            )
        }
    }
}

@Composable
fun DateSection(
    modifier: Modifier = Modifier,
    date: String,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = Primary300
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = "Hari/Tanggal",
                fontSize = 14.sp,
                fontFamily = PoppinsFamily(),
                color = Neutral900,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = formatDateString(date),
                fontSize = 14.sp,
                fontFamily = PoppinsFamily(),
                color = Neutral900
            )
        }
    }
}

@Composable
fun TimeSection(
    modifier: Modifier = Modifier,
    time: String,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = Primary300
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = "Waktu",
                fontSize = 14.sp,
                fontFamily = PoppinsFamily(),
                color = Neutral900,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = time,
                fontSize = 14.sp,
                fontFamily = PoppinsFamily(),
                color = Neutral900
            )
        }
    }
}

@Preview
@Composable
private fun DetailScheduleScreenPrev() {
    DetailMeetingScreen(
        state = DetailMeetingState(),
        meetingId = "0",
        onEvent = {}
    ) {

    }
}