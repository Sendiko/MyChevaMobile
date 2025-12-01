package org.chevalierlab.my.forum.main.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ModeComment
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.theme.Neutral600
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.utils.timeAgo
import org.chevalierlab.my.forum.main.presentation.ForumUi

@Composable
fun ForumPostCard(
    modifier: Modifier = Modifier,
    forum: ForumUi,
    onNavigate: (String) -> Unit,
) {
    val url = forum.profileUrl.replace("http://", "https://")
    Surface(
        onClick = { onNavigate(forum.id) }
    ) {
        Column(
            modifier = modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AsyncImage(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape),
                    model = url.ifBlank { "defaultProfile" },
                    contentDescription = "Profile Picture",
                    contentScale = ContentScale.Crop,
                )
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val name = if (forum.data.data.fullName.split(" ").first() == "Muhammad" || forum.data.data.fullName.split(" ").first() == "Mochamad")
                            forum.data.data.fullName.split(" ")[1]
                        else forum.data.data.fullName.split(" ").first()
                        Text(
                            text = name,
                            fontFamily = PoppinsFamily(),
                            fontSize = 18.sp
                        )
                        Text(
                            text = "@${forum.username}"
                        )
                    }
                    PoppinsText(
                        text = timeAgo(forum.time),
                        fontWeight = FontWeight.Bold,
                        color = Neutral600,
                        fontSize = 12.sp
                    )
                }
            }
            PoppinsText(
                text = forum.content,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
            ) {
                Icon(
                    imageVector = Icons.Rounded.ModeComment,
                    contentDescription = "comment"
                )
                val isEmpty = forum.comment.isEmpty()
                val replies = if (isEmpty) "0" else forum.comment
                PoppinsText(text = replies)
            }
        }
    }
}