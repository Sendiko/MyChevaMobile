package org.chevalierlab.my.forum.replies.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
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
import org.chevalierlab.my.core.ui.theme.Primary500
import org.chevalierlab.my.core.ui.utils.timeAgo
import org.chevalierlab.my.forum.main.presentation.ForumUi

@Composable
fun PostCard(
    modifier: Modifier = Modifier,
    forum: ForumUi
) {
    val url = forum.profileUrl.replace("http://", "https://")
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 16.dp),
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
                    fontSize = 14.sp
                )
            }
        }
        PoppinsText(
            text = forum.content,
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 16.dp),
            fontSize = 16.sp
        )
        HorizontalDivider(color = Primary500, thickness = 2.dp)
    }
}