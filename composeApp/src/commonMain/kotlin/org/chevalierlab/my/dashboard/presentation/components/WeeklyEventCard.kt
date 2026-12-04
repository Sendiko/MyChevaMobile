package org.chevalierlab.my.dashboard.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.core.ui.theme.ChevaElevation
import org.chevalierlab.my.core.ui.theme.ChevaShapes
import org.chevalierlab.my.core.ui.theme.ChevaSpacing
import org.chevalierlab.my.core.ui.theme.ChevaTheme
import org.chevalierlab.my.core.ui.theme.MyChevaTheme
import org.chevalierlab.my.core.ui.theme.chevaShadow
import org.chevalierlab.my.core.ui.utils.formatShortIndonesianDate
import org.chevalierlab.my.meeting.main.presentation.MeetingUi
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun WeeklyEventCard(
    meeting: MeetingUi,
    onClick: (meetingId: String) -> Unit,
    modifier: Modifier = Modifier,
    width: Dp? = 280.dp,
) {
    val isOnline = meeting.type.equals("online", ignoreCase = true)
    val badgeLabel = when {
        isOnline -> "Online"
        meeting.type.equals("onsite", ignoreCase = true) -> "Offline"
        else -> meeting.type.lowercase().replaceFirstChar { it.uppercase() }
    }
    val extendedColors = ChevaTheme.colors
    val badgeContainerColor = if (isOnline) {
        extendedColors.infoContainer
    } else {
        MaterialTheme.colorScheme.secondaryContainer
    }
    val badgeContentColor = if (isOnline) {
        extendedColors.info
    } else {
        MaterialTheme.colorScheme.primary
    }

    Card(
        onClick = { onClick(meeting.id) },
        modifier = modifier
            .then(if (width != null) Modifier.width(width) else Modifier)
            .chevaShadow(
                elevation = ChevaElevation.Subtle,
                shape = ChevaShapes.Lg,
                alpha = ChevaElevation.SubtleAlpha,
            ),
        shape = ChevaShapes.Lg,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(ChevaSpacing.gutterLg),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = ChevaShapes.Full,
                    color = badgeContainerColor,
                    contentColor = badgeContentColor,
                ) {
                    Text(
                        text = badgeLabel,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(
                            horizontal = ChevaSpacing.gutterMd,
                            vertical = ChevaSpacing.gutterXs,
                        ),
                    )
                }

                Text(
                    text = "${formatShortIndonesianDate(meeting.date)} • ${meeting.time.take(5)}",
                    style = ChevaTheme.typography.monoSm,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                )
            }

            Spacer(modifier = Modifier.height(ChevaSpacing.gutterMd))

            Text(
                text = meeting.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(modifier = Modifier.height(ChevaSpacing.gutterSm))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(
                    imageVector = if (isOnline) Icons.Outlined.Videocam else Icons.Outlined.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = meeting.place,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Preview
@Composable
private fun WeeklyEventCardPrev() {
    MyChevaTheme {
        WeeklyEventCard(
            meeting = MeetingUi(
                id = "1",
                name = "Workshop Flutter Riverpod",
                date = "2026-12-01",
                time = "18:30:00",
                type = "OFFLINE",
                place = "Lab Chevalier TULT Lt. 6",
                description = "",
            ),
            onClick = {},
        )
    }
}
