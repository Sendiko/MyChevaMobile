package org.chevalierlab.my.meeting.main.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.core.ui.theme.Info
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary300
import org.chevalierlab.my.core.ui.utils.formatDateString
import org.chevalierlab.my.meeting.main.presentation.MeetingUi
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun MeetingCard(
    modifier: Modifier = Modifier,
    meeting: MeetingUi,
    onClick: (meetingId: String) -> Unit,
) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = Primary300,
            contentColor = Neutral900,
        ),
        onClick = { onClick(meeting.id) }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = meeting.name,
                    fontFamily = PoppinsFamily(),
                    fontSize = 18.sp,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    color = Info,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = meeting.type.uppercase(),
                        fontFamily = PoppinsFamily(),
                        fontSize = 12.sp,
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        color = Neutral50
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.CalendarToday,
                    contentDescription = "event"
                )
                Text(
                    text = "${
                        formatDateString(
                            meeting.date.take(10)
                        )
                    }, ${meeting.time.take(5)}",
                    fontFamily = PoppinsFamily()
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.LocationOn,
                    contentDescription = "event"
                )
                Text(
                    text = meeting.place,
                    fontFamily = PoppinsFamily()
                )
            }
        }
    }
}

@Preview
@Composable
private fun MeetingCardPrev() {
    val data = MeetingUi(
        date = "2005-07-26",
        name = "Pertemuan 2: Introduction to Android Development",
        id = "0",
        time = "00.00",
        type = "ONSITE",
        place = "Indonesia",
    )

    MeetingCard(meeting = data, onClick = {})
}