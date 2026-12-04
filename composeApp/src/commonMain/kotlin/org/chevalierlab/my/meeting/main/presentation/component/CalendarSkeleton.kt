package org.chevalierlab.my.meeting.main.presentation.component

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.core.ui.theme.ChevaShapes

@Composable
fun CalendarSkeleton(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "CalendarSkeletonTransition")
    val pulseColor by transition.animateColor(
        initialValue = MaterialTheme.colorScheme.surfaceContainerLow,
        targetValue = MaterialTheme.colorScheme.surfaceContainerHigh,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 800),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "CalendarSkeletonColor",
    )

    Box(
        modifier = modifier
            .width(52.dp)
            .height(66.dp)
            .clip(ChevaShapes.Lg)
            .background(pulseColor)
    )
}
