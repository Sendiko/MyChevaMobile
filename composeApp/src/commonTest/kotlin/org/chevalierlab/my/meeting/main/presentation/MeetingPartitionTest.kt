package org.chevalierlab.my.meeting.main.presentation

import kotlinx.datetime.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertEquals

class MeetingPartitionTest {

    @Test
    fun partitionMeetingsByTimeSeparatesAndSortsUpcomingAndPast() {
        val now = LocalDateTime(2026, 12, 4, 18, 30)
        val meetings = listOf(
            MeetingUi(
                id = "past-old",
                name = "Kickoff",
                date = "2026-11-20",
                time = "19:00",
                type = "onsite",
                place = "Lab",
                description = "",
            ),
            MeetingUi(
                id = "upcoming-later",
                name = "Workshop 2",
                date = "2026-12-10",
                time = "19:00",
                type = "onsite",
                place = "Lab",
                description = "",
            ),
            MeetingUi(
                id = "past-today",
                name = "Morning Sync",
                date = "2026-12-04",
                time = "09:00",
                type = "online",
                place = "Meet",
                description = "",
            ),
            MeetingUi(
                id = "upcoming-today",
                name = "Evening Sync",
                date = "2026-12-04",
                time = "20:00",
                type = "online",
                place = "Meet",
                description = "",
            ),
            MeetingUi(
                id = "invalid-date",
                name = "TBD",
                date = "invalid",
                time = "",
                type = "online",
                place = "Meet",
                description = "",
            ),
        )

        val (upcoming, past) = partitionMeetingsByTime(meetings, now)

        assertEquals(
            listOf("invalid-date", "upcoming-today", "upcoming-later"),
            upcoming.map { it.id },
        )
        assertEquals(
            listOf("past-today", "past-old"),
            past.map { it.id },
        )
    }
}
