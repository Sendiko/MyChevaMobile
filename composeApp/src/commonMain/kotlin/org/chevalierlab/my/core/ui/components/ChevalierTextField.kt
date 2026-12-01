package org.chevalierlab.my.core.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.core.ui.theme.ChevaMotion
import org.chevalierlab.my.core.ui.theme.ChevaShapes
import org.chevalierlab.my.core.ui.theme.ChevaSpacing
import org.chevalierlab.my.core.ui.theme.MyChevaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
private fun chevaTextFieldColors(
    containerColor: Color,
): TextFieldColors {
    val colorScheme = MaterialTheme.colorScheme
    return OutlinedTextFieldDefaults.colors(
        unfocusedContainerColor = containerColor,
        focusedContainerColor = colorScheme.surfaceContainerLowest,
        disabledContainerColor = colorScheme.surfaceDim,
        errorContainerColor = containerColor,
        unfocusedBorderColor = colorScheme.outlineVariant,
        focusedBorderColor = colorScheme.primary,
        disabledBorderColor = colorScheme.outlineVariant.copy(alpha = 0.5f),
        errorBorderColor = colorScheme.error,
        unfocusedLeadingIconColor = colorScheme.onSurfaceVariant,
        focusedLeadingIconColor = colorScheme.primary,
        errorLeadingIconColor = colorScheme.error,
        unfocusedTrailingIconColor = colorScheme.onSurfaceVariant,
        focusedTrailingIconColor = colorScheme.onSurfaceVariant,
        errorTrailingIconColor = colorScheme.error,
        unfocusedPlaceholderColor = colorScheme.onSurfaceVariant,
        focusedPlaceholderColor = colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
        unfocusedTextColor = colorScheme.onSurface,
        focusedTextColor = colorScheme.onSurface,
        errorTextColor = colorScheme.onSurface,
        unfocusedSupportingTextColor = colorScheme.onSurfaceVariant,
        focusedSupportingTextColor = colorScheme.onSurfaceVariant,
        errorSupportingTextColor = colorScheme.error,
        cursorColor = colorScheme.primary,
        errorCursorColor = colorScheme.error,
    )
}

/**
 * Standard text input field (`input-field-text` from DESIGN.md) with optional top field label,
 * 16dp (`md`) rounded geometry, and hairline `outlineVariant` border.
 */
@Composable
fun ChevaTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    fieldLabel: String? = null,
    placeholder: String = "",
    supportingText: String? = null,
    isError: Boolean = false,
    enabled: Boolean = true,
    singleLine: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    onClearClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        if (!fieldLabel.isNullOrBlank()) {
            Text(
                text = fieldLabel,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = ChevaSpacing.minTouchTarget),
            enabled = enabled,
            isError = isError,
            singleLine = singleLine,
            keyboardOptions = keyboardOptions,
            visualTransformation = visualTransformation,
            textStyle = MaterialTheme.typography.bodyLarge,
            shape = ChevaShapes.Md,
            colors = chevaTextFieldColors(MaterialTheme.colorScheme.surfaceContainerLow),
            placeholder = if (placeholder.isNotBlank()) {
                {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            } else {
                null
            },
            supportingText = if (!supportingText.isNullOrBlank()) {
                {
                    Text(
                        text = supportingText,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            } else {
                null
            },
            trailingIcon = if (onClearClick != null) {
                {
                    AnimatedVisibility(
                        visible = value.isNotBlank(),
                        enter = fadeIn(ChevaMotion.stateChangeSpec()),
                        exit = fadeOut(ChevaMotion.stateChangeSpec()),
                    ) {
                        IconButton(onClick = onClearClick) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "Hapus teks",
                            )
                        }
                    }
                }
            } else {
                null
            },
        )
    }
}

/**
 * Icon-equipped input field (`input-field-icon` from DESIGN.md).
 */
@Composable
fun ChevaIconTextField(
    value: String,
    onValueChange: (String) -> Unit,
    leadingIcon: ImageVector,
    modifier: Modifier = Modifier,
    fieldLabel: String? = null,
    placeholder: String = "",
    supportingText: String? = null,
    isError: Boolean = false,
    enabled: Boolean = true,
    singleLine: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    trailingContent: (@Composable () -> Unit)? = null,
    onClearClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        if (!fieldLabel.isNullOrBlank()) {
            Text(
                text = fieldLabel,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = ChevaSpacing.minTouchTarget),
            enabled = enabled,
            isError = isError,
            singleLine = singleLine,
            keyboardOptions = keyboardOptions,
            textStyle = MaterialTheme.typography.bodyLarge,
            shape = ChevaShapes.Md,
            colors = chevaTextFieldColors(MaterialTheme.colorScheme.surfaceContainerLow),
            leadingIcon = {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                )
            },
            placeholder = if (placeholder.isNotBlank()) {
                {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            } else {
                null
            },
            supportingText = if (!supportingText.isNullOrBlank()) {
                {
                    Text(
                        text = supportingText,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            } else {
                null
            },
            trailingIcon = trailingContent ?: if (onClearClick != null) {
                {
                    AnimatedVisibility(
                        visible = value.isNotBlank(),
                        enter = fadeIn(ChevaMotion.stateChangeSpec()),
                        exit = fadeOut(ChevaMotion.stateChangeSpec()),
                    ) {
                        IconButton(onClick = onClearClick) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "Hapus teks",
                            )
                        }
                    }
                }
            } else {
                null
            },
        )
    }
}

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    label: String = "",
    onClearClick: () -> Unit,
    leadingIcon: @Composable () -> Unit = {},
    keyboardOption: KeyboardOptions = KeyboardOptions(),
    isError: Boolean = false,
    supportingText: String = "",
    type: TextFieldType = TextFieldType.Primary,
    singleLine: Boolean = true,
) {
    val containerColor = if (type == TextFieldType.Primary) {
        MaterialTheme.colorScheme.surfaceContainerLow
    } else {
        MaterialTheme.colorScheme.surfaceContainerLowest
    }

    OutlinedTextField(
        modifier = modifier.heightIn(min = ChevaSpacing.minTouchTarget),
        value = value,
        onValueChange = onValueChange,
        leadingIcon = leadingIcon,
        isError = isError,
        keyboardOptions = keyboardOption,
        singleLine = singleLine,
        textStyle = MaterialTheme.typography.bodyLarge,
        shape = ChevaShapes.Md,
        supportingText = if (supportingText.isNotBlank()) {
            {
                Text(
                    text = supportingText,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        } else {
            null
        },
        colors = chevaTextFieldColors(containerColor),
        placeholder = {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
            )
        },
        trailingIcon = {
            AnimatedVisibility(
                visible = value.isNotBlank(),
                enter = fadeIn(ChevaMotion.stateChangeSpec()),
                exit = fadeOut(ChevaMotion.stateChangeSpec()),
            ) {
                IconButton(onClick = onClearClick) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "clear",
                    )
                }
            }
        },
    )
}

@Preview
@Composable
private fun CustomTextFieldPrev() {
    MyChevaTheme {
        Surface {
            CustomTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                value = "",
                onValueChange = {},
                label = "Username",
                onClearClick = {},
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                    )
                },
            )
        }
    }
}

@Composable
fun CustomPasswordTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    onPasswordToggle: (Boolean) -> Unit,
    label: String = "",
    isVisible: Boolean = false,
    leadingIcon: @Composable () -> Unit = {},
    isError: Boolean = false,
    supportingText: String = "",
    type: TextFieldType = TextFieldType.Primary,
    singleLine: Boolean = true
) {
    val containerColor = if (type == TextFieldType.Primary) {
        MaterialTheme.colorScheme.surfaceContainerLow
    } else {
        MaterialTheme.colorScheme.surfaceContainerLowest
    }

    OutlinedTextField(
        modifier = modifier.heightIn(min = ChevaSpacing.minTouchTarget),
        value = value,
        onValueChange = onValueChange,
        isError = isError,
        textStyle = MaterialTheme.typography.bodyLarge,
        shape = ChevaShapes.Md,
        singleLine = singleLine,
        supportingText = if (supportingText.isNotBlank()) {
            {
                Text(
                    text = supportingText,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        } else {
            null
        },
        colors = chevaTextFieldColors(containerColor),
        leadingIcon = leadingIcon,
        trailingIcon = {
            if (isVisible) {
                IconButton(onClick = { onPasswordToggle(false) }) {
                    Icon(
                        imageVector = Icons.Outlined.Visibility,
                        contentDescription = "visible",
                    )
                }
            } else {
                IconButton(onClick = { onPasswordToggle(true) }) {
                    Icon(
                        imageVector = Icons.Outlined.VisibilityOff,
                        contentDescription = "not visible",
                    )
                }
            }
        },
        placeholder = {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
            )
        },
        visualTransformation = if (isVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
        ),
    )
}
