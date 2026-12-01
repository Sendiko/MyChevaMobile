package org.chevalierlab.my.core.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.chevalierlab.my.core.ui.theme.ChevaElevation
import org.chevalierlab.my.core.ui.theme.ChevaMotion
import org.chevalierlab.my.core.ui.theme.ChevaShapes
import org.chevalierlab.my.core.ui.theme.ChevaSpacing
import org.chevalierlab.my.core.ui.theme.ChevaTheme
import org.chevalierlab.my.core.ui.theme.chevaShadow

/**
 * Standard Material 3 modal dialog (`modal-standard` from DESIGN.md).
 * Features 24dp (`xl`) corner radius, espresso ambient shadow, and 250ms/180ms motion.
 */
@Composable
fun ChevaModal(
    title: String,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    confirmText: String? = null,
    onConfirm: (() -> Unit)? = null,
    dismissText: String? = null,
    onDismiss: (() -> Unit)? = null,
    properties: DialogProperties = DialogProperties(),
    content: @Composable ColumnScope.() -> Unit = {},
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = properties,
    ) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(ChevaMotion.surfaceEnterSpec()) +
                scaleIn(initialScale = 0.94f, animationSpec = ChevaMotion.surfaceEnterSpec()),
            exit = fadeOut(ChevaMotion.surfaceExitSpec()) +
                scaleOut(targetScale = 0.96f, animationSpec = ChevaMotion.surfaceExitSpec()),
        ) {
            Surface(
                modifier = modifier
                    .fillMaxWidth()
                    .chevaShadow(
                        elevation = ChevaElevation.Modal,
                        shape = ChevaShapes.Xl,
                        alpha = ChevaElevation.EmphasisAlpha,
                    ),
                shape = ChevaShapes.Xl,
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                contentColor = MaterialTheme.colorScheme.onSurface,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(ChevaSpacing.gutterXl),
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(ChevaSpacing.gutterSm))
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Spacer(modifier = Modifier.height(ChevaSpacing.gutterLg))
                    content()
                    if (confirmText != null || dismissText != null) {
                        Spacer(modifier = Modifier.height(ChevaSpacing.gutterXl))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (dismissText != null) {
                                TextButton(
                                    onClick = { (onDismiss ?: onDismissRequest)() },
                                    modifier = Modifier.heightIn(min = ChevaSpacing.minTouchTarget),
                                    shape = ChevaShapes.Md,
                                ) {
                                    Text(
                                        text = dismissText,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                            if (dismissText != null && confirmText != null) {
                                Spacer(modifier = Modifier.width(ChevaSpacing.gutterSm))
                            }
                            if (confirmText != null && onConfirm != null) {
                                Button(
                                    onClick = onConfirm,
                                    modifier = Modifier.heightIn(min = ChevaSpacing.minTouchTarget),
                                    shape = ChevaShapes.Md,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary,
                                    ),
                                ) {
                                    Text(
                                        text = confirmText,
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

enum class ChevaAlertType {
    Info,
    Success,
    Warning,
    Error,
}

/**
 * Confirmation / alert modal (`modal-alert` from DESIGN.md) with semantic icon header.
 */
@Composable
fun ChevaAlertDialog(
    title: String,
    message: String,
    confirmText: String,
    onConfirm: () -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    dismissText: String? = "Batal",
    icon: ImageVector? = null,
    alertType: ChevaAlertType = ChevaAlertType.Info,
) {
    val extended = ChevaTheme.colors
    val (badgeContainer, badgeContent, confirmColor) = when (alertType) {
        ChevaAlertType.Info -> Triple(
            extended.infoContainer,
            extended.onInfoContainer,
            MaterialTheme.colorScheme.primary,
        )

        ChevaAlertType.Success -> Triple(
            extended.successContainer,
            extended.onSuccessContainer,
            extended.success,
        )

        ChevaAlertType.Warning -> Triple(
            extended.warningContainer,
            extended.onWarningContainer,
            MaterialTheme.colorScheme.primary,
        )

        ChevaAlertType.Error -> Triple(
            MaterialTheme.colorScheme.errorContainer,
            MaterialTheme.colorScheme.onErrorContainer,
            MaterialTheme.colorScheme.error,
        )
    }

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Dialog(onDismissRequest = onDismissRequest) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(ChevaMotion.surfaceEnterSpec()) +
                scaleIn(initialScale = 0.94f, animationSpec = ChevaMotion.surfaceEnterSpec()),
            exit = fadeOut(ChevaMotion.surfaceExitSpec()) +
                scaleOut(targetScale = 0.96f, animationSpec = ChevaMotion.surfaceExitSpec()),
        ) {
            Surface(
                modifier = modifier
                    .fillMaxWidth()
                    .chevaShadow(
                        elevation = ChevaElevation.Modal,
                        shape = ChevaShapes.Xl,
                        alpha = ChevaElevation.EmphasisAlpha,
                    ),
                shape = ChevaShapes.Xl,
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                contentColor = MaterialTheme.colorScheme.onSurface,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(ChevaSpacing.gutterXl),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if (icon != null) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(ChevaShapes.Full)
                                .background(badgeContainer),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = badgeContent,
                                modifier = Modifier.size(24.dp),
                            )
                        }
                        Spacer(modifier = Modifier.height(ChevaSpacing.gutterLg))
                    }

                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Spacer(modifier = Modifier.height(ChevaSpacing.gutterSm))
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(modifier = Modifier.height(ChevaSpacing.gutterXl))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(ChevaSpacing.gutterMd),
                    ) {
                        if (!dismissText.isNullOrBlank()) {
                            ChevaSecondaryButton(
                                text = dismissText,
                                onClick = onDismissRequest,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        Button(
                            onClick = onConfirm,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = ChevaSpacing.minTouchTarget),
                            shape = ChevaShapes.Md,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = confirmColor,
                                contentColor = Color.White,
                            ),
                        ) {
                            Text(
                                text = confirmText,
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Bottom sheet drawer (`modal-drawer` from DESIGN.md) with 24dp (`xl`) top corners,
 * `surfaceContainerLowest` (#FFFFFF) background, and `pageMargin` (20dp) horizontal padding.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChevaBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    content: @Composable ColumnScope.() -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        shape = ChevaShapes.SheetTop,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        contentColor = MaterialTheme.colorScheme.onSurface,
        scrimColor = MaterialTheme.colorScheme.scrim.copy(alpha = 0.32f),
        dragHandle = {
            BottomSheetDefaults.DragHandle(
                color = MaterialTheme.colorScheme.outlineVariant,
            )
        },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = ChevaSpacing.pageMargin,
                    end = ChevaSpacing.pageMargin,
                    bottom = ChevaSpacing.gutterXl,
                ),
        ) {
            if (!title.isNullOrBlank()) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                )
                Spacer(modifier = Modifier.height(ChevaSpacing.gutterLg))
            }
            content()
        }
    }
}
