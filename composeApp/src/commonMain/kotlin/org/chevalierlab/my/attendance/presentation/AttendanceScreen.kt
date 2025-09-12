package org.chevalierlab.my.attendance.presentation

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.runtime.Composable

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
expect fun SharedTransitionScope.AttendanceScreen(
    state: AttendanceState,
    onEvent: (AttendanceEvent) -> Unit,
    onNavigateBack: () -> Unit,
    animatedContentScope: AnimatedContentScope
)