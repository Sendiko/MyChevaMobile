package org.chevalierlab.my.announcement.main.presentation

import org.chevalierlab.my.announcement.main.domain.models.Announcement

sealed class AnnouncementEvent {
    data class OnAddBookmark(val announcement: Announcement): AnnouncementEvent()
    data class OnLoadAnnouncements(val token: String): AnnouncementEvent()
    data object OnClearState: AnnouncementEvent()
}