package org.chevalierlab.my.meeting.main.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.datetime.*
import kotlinx.datetime.LocalDate
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun Calendar(paddingValues: PaddingValues) {

    val today: LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault())
    val daysToSubtract = today.dayOfWeek.ordinal.toLong()
    val startOfWeek = today.minus(daysToSubtract, DateTimeUnit.DAY)

    val weekDays: List<LocalDate> = List(7) { index ->
        startOfWeek.plus(index.toLong(), DateTimeUnit.DAY)
    }

    val monthName = today.month.name.lowercase()
        .replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
            .padding(paddingValues),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = monthName,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = PoppinsFamily()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            weekDays.forEach { date ->
                val dayShortName = date.dayOfWeek.name.take(3)
                Text(
                    text = dayShortName,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontFamily = PoppinsFamily()
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            weekDays.forEach { date ->
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val isToday = date == today
                    Text(
                        text = "${date.day}",
                        fontSize = 16.sp,
                        fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal,
                        color = if (isToday) Color.Blue else Color.Black,
                        fontFamily = PoppinsFamily()
                    )
                    Spacer(
                        modifier = Modifier
                            .height(2.dp)
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                            .background(if (isToday) Color.Blue else Color.Transparent)
                    )
                }
            }
        }
    }
}