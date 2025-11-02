package org.chevalierlab.my.announcement.bookmark.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.BookmarkRemove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.chevalierlab.my.announcement.bookmark.presentation.BookmarkUi
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.utils.timeAgo

@Composable
fun BookmarkCard(
    modifier: Modifier = Modifier,
    bookmark: BookmarkUi,
    onRemoveBookmark: () -> Unit,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            AsyncImage(
                model = bookmark.profileUrl,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                PoppinsText(
                    text = bookmark.username,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                )
                PoppinsText(
                    text = timeAgo(bookmark.time),
                    color = Color.Gray,
                )
            }
        }
        PoppinsText(
            text = bookmark.title,
            modifier = Modifier.fillMaxWidth(),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )
        PoppinsText(
            text = bookmark.content,
            modifier = Modifier.fillMaxWidth()
        )
        IconButton(onClick = { onRemoveBookmark() }) {
            Icon(
                imageVector = Icons.Default.BookmarkRemove,
                contentDescription = "add to boormark"
            )
        }
    }
}