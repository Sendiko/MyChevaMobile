package org.chevalierlab.my.roadmap.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary300
import org.chevalierlab.my.roadmap.presentation.RoadMapUi
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun RoadMapCard(
    modifier: Modifier = Modifier,
    roadmap: RoadMapUi
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Primary300,
            contentColor = Neutral900
        ),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = roadmap.title,
                fontFamily = PoppinsFamily(),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = roadmap.desc,
                fontFamily = PoppinsFamily(),
            )
        }
    }
}

@Preview
@Composable
private fun RoadMapCardPrev() {
    Surface {
        val data = RoadMapUi(
            divisionId = 0,
            title = "Lorem Ipsum",
            desc = "Lorem ipsum dolot sir amet adios forosum el kontole"
        )
        RoadMapCard(roadmap = data, modifier = Modifier.padding(16.dp))
    }
}