package org.chevalierlab.my.announcement.main.data.core

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.chevalierlab.my.announcement.main.domain.models.Announcement

@Entity(tableName = "announcement")
data class AnnouncementEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val profileUrl: String,
    val username: String,
    val timeStamp: String,
    val title: String,
    val content: String,
    val imageUrl: String = "",
) {
    fun toDomain(): org.chevalierlab.my.announcement.main.domain.models.Announcement {
        return _root_ide_package_.org.chevalierlab.my.announcement.main.domain.models.Announcement(
            id = id,
            profileUrl = profileUrl,
            username = username,
            timeStamp = timeStamp,
            title = title,
            content = content,
            imageUrl = imageUrl,
        )
    }
}