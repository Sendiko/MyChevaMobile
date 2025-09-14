package org.chevalierlab.my.announcement.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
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
import org.chevalierlab.my.announcement.presentation.AnnouncementUi
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.utils.timeAgo


@Composable
fun AnnouncementCard(
    modifier: Modifier = Modifier,
    announcement: AnnouncementUi,
    onAddBookMark: () -> Unit,
) {
    Card(
        modifier = modifier
            .shadow(elevation = 4.dp, shape = CardDefaults.shape),
        colors = CardDefaults.cardColors(
            containerColor = Neutral50,
            contentColor = Neutral900
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.End
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                AsyncImage(
                    model = announcement.profileUrl,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape),
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = announcement.username,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = PoppinsFamily()
                    )
                    Text(
                        text = timeAgo(announcement.time),
                        color = androidx.compose.ui.graphics.Color.Gray,
                        fontFamily = PoppinsFamily()
                    )
                }
            }
            Text(
                text = announcement.content,
                modifier = Modifier.fillMaxWidth(),
                fontFamily = PoppinsFamily()
            )
            IconButton(onClick = { onAddBookMark() }) {
                Icon(
                    imageVector = Icons.Default.BookmarkBorder,
                    contentDescription = "add to bookmark"
                )
            }
        }
    }
}