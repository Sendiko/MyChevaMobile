package org.chevalierlab.my.announcement.main.presentation

import org.chevalierlab.my.announcement.main.domain.models.Announcement

sealed class AnnouncementEvent {
    data class OnAddBookmark(val announcement: org.chevalierlab.my.announcement.main.domain.models.Announcement): org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent()
    data class OnLoadAnnouncements(val token: String): org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent()
    data object OnClearState: org.chevalierlab.my.announcement.main.presentation.AnnouncementEvent()
}