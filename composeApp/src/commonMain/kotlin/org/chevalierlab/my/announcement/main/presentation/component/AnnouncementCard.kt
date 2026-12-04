package org.chevalierlab.my.announcement.main.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.chevalierlab.my.announcement.main.presentation.AnnouncementUi
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.utils.timeAgo


@Composable
fun AnnouncementCard(
    modifier: Modifier = Modifier,
    announcement: AnnouncementUi,
    onAddBookMark: () -> Unit,
) {
    Card(
        shape = CardDefaults.shape,
        modifier = modifier
            .shadow(elevation = 4.dp, shape = CardDefaults.shape),
        colors = CardDefaults.cardColors(
            containerColor = Neutral50,
            contentColor = Neutral900
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                AsyncImage(
                    model = announcement.profileUrl,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape),
                    contentDescription = announcement.username,
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    PoppinsText(
                        text = announcement.username,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    PoppinsText(
                        text = timeAgo(announcement.time),
                        color = androidx.compose.ui.graphics.Color.Gray,
                    )
                }
            }
            if (!announcement.imageUrl.isNullOrBlank()) {
                AsyncImage(
                    model = announcement.imageUrl,
                    modifier = Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp)),
                    contentDescription = announcement.title,
                    contentScale = ContentScale.Crop
                )
            }
            PoppinsText(
                text = announcement.title,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
            PoppinsText(
                text = announcement.content,
                modifier = Modifier.fillMaxWidth(),
            )
            IconButton(
                onClick = onAddBookMark
            ) {
                Icon(
                    imageVector = if (announcement.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    contentDescription = "add to bookmark"
                )
            }
        }
    }
}