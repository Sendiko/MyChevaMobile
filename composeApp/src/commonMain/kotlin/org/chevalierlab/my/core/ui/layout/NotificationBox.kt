package org.chevalierlab.my.core.ui.layout

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.chevalierlab.my.core.ui.layout.library.ContentBoxWithNotification
import org.chevalierlab.my.core.ui.theme.ChevaTheme

@Composable
fun NotificationBox(
    message: String,
    isErrorNotification: Boolean = false,
    isLoading: Boolean = false,
    content: @Composable () -> Unit
) {
    val extendedColors = ChevaTheme.colors
    ContentBoxWithNotification(
        message = message,
        isErrorNotification = isErrorNotification,
        isLoading = isLoading,
        containerColor = extendedColors.success,
        contentColor = extendedColors.onSuccess,
        errorContainerColor = MaterialTheme.colorScheme.error,
        contentErrorColor = MaterialTheme.colorScheme.onError,
        loadingContainerColor = extendedColors.info,
        loadingContentColor = extendedColors.onInfo,
        textStyle = MaterialTheme.typography.bodyMedium,
        content = content
    )
}
