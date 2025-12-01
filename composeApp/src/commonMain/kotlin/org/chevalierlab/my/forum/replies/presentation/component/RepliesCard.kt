package org.chevalierlab.my.forum.replies.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.utils.timeAgo
import org.chevalierlab.my.forum.replies.presentation.RepliesUi

@Composable
fun RepliesCard(
    modifier: Modifier = Modifier,
    comment: RepliesUi,
) {
    val url = comment.profileUrl.replace("http://", "https://")
    Column(
        modifier = modifier
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AsyncImage(
                    model = url.ifBlank { "defaultProfile" },
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape),
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val name = if (comment.data.fullName.split(" ").first() == "Muhammad" || comment.data.fullName.split(" ").first() == "Mochamad")
                        comment.data.fullName.split(" ")[1]
                    else comment.data.fullName.split(" ").first()
                    Text(
                        text = name,
                        fontFamily = PoppinsFamily(),
                        fontSize = 18.sp
                    )
                    Text(
                        text = "@${comment.username}"
                    )
                }
            }
            PoppinsText(
                text = timeAgo(comment.time),
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
        PoppinsText(text = comment.content)
    }
}