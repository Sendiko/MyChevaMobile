package org.chevalierlab.my.core.ui.layout.library

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.core.ui.theme.ChevaMotion
import org.chevalierlab.my.core.ui.theme.ChevaSpacing

/**
 * Sendiko's custom notification composables!.
 *
 * In addition to this component, also recommended to use LaunchedEffect to set and clear the state of ContentBoxWithNotificaition
 *
 * @param message for the message that will be shown in the notification.
 * @param isErrorNotification the error notification will show with red color.
 * @param isLoading show loading indicator notification.
 * @param content for the screen content inside.
 * @param containerColor color for the background box.
 * @param errorContainerColor color for the background box when error.
 * @param contentColor color for content text.
 * @param contentErrorColor color for content text when error.
 * @param loadingContainerColor color for the background box when loading.
 * @param loadingContentColor color for content text when loading.
 * @param textStyle for the text style.
 *
 * @author Sendiko
 *
 * */
@Composable
fun ContentBoxWithNotification(
    message: String,
    isErrorNotification: Boolean = false,
    isLoading: Boolean = false,
    content: @Composable (() -> Unit),
    containerColor: Color = MaterialTheme.colorScheme.tertiaryContainer,
    errorContainerColor: Color = MaterialTheme.colorScheme.errorContainer,
    contentColor: Color = MaterialTheme.colorScheme.onTertiaryContainer,
    contentErrorColor: Color = MaterialTheme.colorScheme.onErrorContainer,
    loadingContainerColor: Color = MaterialTheme.colorScheme.tertiaryContainer,
    loadingContentColor: Color = MaterialTheme.colorScheme.onTertiaryContainer,
    textStyle: TextStyle = TextStyle(),
) {
    Box {
        content()
        Notification(
            message = message,
            isVisible = message.isNotBlank() && !isLoading,
            isErrorNotification = isErrorNotification,
            textStyle = textStyle,
            errorContainerColor = errorContainerColor,
            contentErrorColor = contentErrorColor,
            containerColor = containerColor,
            contentColor = contentColor,
        )
        LoadingIndicator(
            isLoading = isLoading,
            indicatorColor = loadingContainerColor,
        )
    }
}

/**
 *
 * The notification that will be shown.
 *
 * @param message the message that will be shown.
 * @param isVisible when the notification comes up.
 * @param isErrorNotification shown red notification.
 *
 * */
@Composable
fun Notification(
    message: String,
    isVisible: Boolean,
    isErrorNotification: Boolean = false,
    containerColor: Color = MaterialTheme.colorScheme.tertiaryContainer,
    errorContainerColor: Color = MaterialTheme.colorScheme.errorContainer,
    contentColor: Color = MaterialTheme.colorScheme.onTertiaryContainer,
    contentErrorColor: Color = MaterialTheme.colorScheme.onErrorContainer,
    textStyle: TextStyle = TextStyle()
) {
    val statusBarHeight: Dp = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    AnimatedVisibility(
        visible = isVisible,
        enter = expandVertically(animationSpec = ChevaMotion.surfaceEnterSpec()),
        exit = shrinkVertically(animationSpec = ChevaMotion.surfaceExitSpec())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(if (isErrorNotification) errorContainerColor else containerColor),
            content = {
                Text(
                    text = message,
                    modifier = Modifier.padding(
                        top = statusBarHeight + ChevaSpacing.gutterMd,
                        end = ChevaSpacing.pageMargin,
                        start = ChevaSpacing.pageMargin,
                        bottom = ChevaSpacing.gutterMd,
                    ),
                    color = if (isErrorNotification) contentErrorColor else contentColor,
                    style = textStyle
                )
            }
        )
    }
}

/**
 *
 * The loading indicator
 *
 * @param isLoading to determine if the loading indicator should show.
 *
 * */
@Composable
fun LoadingIndicator(
    isLoading: Boolean,
    indicatorColor: Color = MaterialTheme.colorScheme.primary,
) {
    AnimatedVisibility(
        visible = isLoading,
        enter = fadeIn(animationSpec = ChevaMotion.surfaceEnterSpec()),
        exit = fadeOut(animationSpec = ChevaMotion.surfaceExitSpec())
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.5f)),
            contentAlignment = Alignment.Center,
            content = {
                CircularProgressIndicator(
                    modifier = Modifier.size(48.dp),
                    strokeWidth = 3.dp,
                    color = indicatorColor
                )
            }
        )
    }
}
