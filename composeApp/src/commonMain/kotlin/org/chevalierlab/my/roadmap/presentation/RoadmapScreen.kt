package org.chevalierlab.my.roadmap.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.core.ui.components.CardSkeleton
import mychevamobile.composeapp.generated.resources.Res
import mychevamobile.composeapp.generated.resources.empty
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.roadmap.presentation.component.RoadMapCard
import org.jetbrains.compose.resources.painterResource
import com.mycheva.app.roadmap.presentation.RoadMapEvent
import kotlinx.coroutines.delay
import org.chevalierlab.my.core.ui.components.CenteredAppBar
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.Neutral900

@OptIn(ExperimentalSharedTransitionApi::class, ExperimentalMaterial3Api::class)
@Composable
fun SharedTransitionScope.RoadMapScreen(
    state: RoadMapState,
    onEvent: (RoadMapEvent) -> Unit,
    animationVisibility: AnimatedVisibilityScope,
    onNavigateBack: () -> Unit,
    divisionId: String,
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    LaunchedEffect(key1 = state.token, key2 = divisionId) {
        if (state.token.isNotBlank() && divisionId.isNotBlank())
            onEvent(RoadMapEvent.OnLoadData(token = state.token, divisionId = divisionId))
    }

    LaunchedEffect(key1 = state.notificationMessage) {
        if (state.notificationMessage.asString().isNotBlank()) {
            delay(2000)
            onEvent(RoadMapEvent.OnClearState)
        }
    }

    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isLoading = false,
        isErrorNotification = state.isRequestFailed
    ) {
        Scaffold(
            modifier = Modifier
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = "roadmap"),
                    animatedVisibilityScope = animationVisibility
                ),
            topBar = {
                CenteredAppBar(
                    title = "Roadmap",
                    scrollBehavior = scrollBehavior,
                    onNavigateBack = onNavigateBack
                )
            },
            content = { paddingValues ->
                LazyColumn(
                    contentPadding = PaddingValues(
                        top = paddingValues.calculateTopPadding() + 16.dp,
                        start = 16.dp,
                        end = 16.dp
                    ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
                ) {
                    item {
                        AnimatedVisibility(!state.isLoading && state.roadMaps.isEmpty()) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    modifier = Modifier.size(256.dp),
                                    painter = painterResource(resource = Res.drawable.empty),
                                    contentDescription = "Konten tidak ditemukan."
                                )
                            }
                        }
                    }
                    item {
                        (1..5).forEach { _ ->
                            AnimatedVisibility(
                                visible = state.isLoading && state.roadMaps.isEmpty(),
                                enter = expandVertically(),
                                exit = shrinkVertically()
                            ) {
                                CardSkeleton(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 16.dp)
                                )
                            }
                        }
                    }
                    items(state.roadMaps) { roadmap ->
                        RoadMapCard(
                            roadmap = roadmap,
                            modifier = Modifier
                                .padding(bottom = 16.dp)
                                .fillMaxWidth(),
                        )
                        if (state.roadMaps.last() != roadmap) {
                            Icon(
                                imageVector = Icons.Rounded.ArrowDownward,
                                contentDescription = "next",
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                        } else {
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                }
            }
        )
    }
}
