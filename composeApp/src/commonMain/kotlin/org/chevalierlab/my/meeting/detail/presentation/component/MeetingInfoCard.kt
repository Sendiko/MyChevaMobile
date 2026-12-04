package org.chevalierlab.my.meeting.detail.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.core.ui.theme.ChevaShapes
import org.chevalierlab.my.core.ui.theme.ChevaSpacing
import org.chevalierlab.my.core.ui.theme.MyChevaTheme
import org.chevalierlab.my.core.ui.utils.formatFullIndonesianDate
import org.chevalierlab.my.meeting.detail.domain.isValidUrl
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun MeetingInfoCard(
    date: String,
    time: String,
    place: String,
    isOnline: Boolean,
    modifier: Modifier = Modifier,
) {
    val uriHandler = LocalUriHandler.current
    val isClickableLink = isOnline && isValidUrl(place)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = ChevaShapes.Lg,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(ChevaSpacing.gutterLg),
            verticalArrangement = Arrangement.spacedBy(ChevaSpacing.gutterLg),
        ) {
            MeetingInfoRow(
                icon = Icons.Outlined.CalendarToday,
                label = "Tanggal",
                value = formatFullIndonesianDate(date),
            )
            MeetingInfoRow(
                icon = Icons.Outlined.Schedule,
                label = "Waktu",
                value = formatMeetingTime(time),
            )
            MeetingInfoRow(
                icon = if (isOnline) Icons.Outlined.Videocam else Icons.Outlined.LocationOn,
                label = "Lokasi",
                value = place.ifBlank { "-" },
                isLink = isClickableLink,
                onClick = if (isClickableLink) {
                    { uriHandler.openUri(place) }
                } else {
                    null
                },
            )
        }
    }
}

@Composable
private fun MeetingInfoRow(
    icon: ImageVector,
    label: String,
    value: String,
    isLink: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(ChevaSpacing.gutterMd),
    ) {
        Surface(
            modifier = Modifier.size(40.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            contentColor = MaterialTheme.colorScheme.primary,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                color = if (isLink) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                textDecoration = if (isLink) TextDecoration.Underline else TextDecoration.None,
                modifier = if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                },
            )
        }
    }
}

private fun formatMeetingTime(rawTime: String): String {
    val trimmed = rawTime.trim()
    if (trimmed.isEmpty()) return "-"
    if (trimmed.contains("WIB", ignoreCase = true) || trimmed.contains("-") || trimmed.contains("–")) {
        return trimmed
    }
    return "${trimmed.take(5)} WIB"
}

@Preview
@Composable
private fun MeetingInfoCardPrev() {
    MyChevaTheme {
        MeetingInfoCard(
            date = "2026-12-01",
            time = "18:30 – 20:30 WIB",
            place = "Lab Chevalier, Gedung TULT Lt. 6\nRuang 06.12",
            isOnline = false,
        )
    }
}
