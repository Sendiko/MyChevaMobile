package org.chevalierlab.my.core.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.core.ui.theme.Neutral300
import org.chevalierlab.my.core.ui.theme.Neutral700
import org.chevalierlab.my.core.ui.theme.Neutral800
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary300
import org.chevalierlab.my.core.ui.theme.Primary700
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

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
    val containerColor = if (type == TextFieldType.Primary) Primary300 else Neutral300
    val contentColor = if (type == TextFieldType.Primary) Primary700 else Neutral700
    OutlinedTextField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        leadingIcon = leadingIcon,
        isError = isError,
        keyboardOptions = keyboardOption,
        singleLine = singleLine,
        textStyle = TextStyle(fontFamily = PoppinsFamily()),
        shape = RoundedCornerShape(8.dp),
        supportingText = {
            Text(text = supportingText, fontFamily = PoppinsFamily(), color = contentColor)
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = containerColor,
            focusedContainerColor = containerColor,
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = Color.Transparent,
            unfocusedLeadingIconColor = Neutral800,
            focusedLeadingIconColor = Neutral800,
            unfocusedTrailingIconColor = Neutral800,
            focusedTrailingIconColor = Neutral800,
            unfocusedPlaceholderColor = Neutral800,
            focusedPlaceholderColor = Neutral800,
            unfocusedTextColor = Neutral800,
            focusedTextColor = Neutral900,
            unfocusedSupportingTextColor = Neutral800,
            errorBorderColor = Color.Transparent,
            errorContainerColor = containerColor,
        ),
        placeholder = {
            Text(text = label, fontFamily = PoppinsFamily())
        },
        trailingIcon = {
            AnimatedVisibility(visible = value.isNotBlank()) {
                IconButton(onClick = onClearClick) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "clear",
                        tint = contentColor
                    )
                }
            }
        },
    )
}

@Preview
@Composable
private fun CustomTextFieldPrev() {
    Surface {
        CustomTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            value = "",
            onValueChange = {},
            label = "Username",
            onClearClick = { /*TODO*/ },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null
                )
            },
        )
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
    val containerColor = if (type == TextFieldType.Primary) Primary300 else Neutral300
    val contentColor = if (type == TextFieldType.White) Primary700 else Neutral700
    OutlinedTextField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        isError = isError,
        textStyle = TextStyle(fontFamily = PoppinsFamily()),
        shape = RoundedCornerShape(8.dp),
        singleLine = singleLine,
        supportingText = {
            Text(text = supportingText)
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = containerColor,
            focusedContainerColor = containerColor,
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = Color.Transparent,
            unfocusedLeadingIconColor = Neutral800,
            focusedLeadingIconColor = Neutral800,
            unfocusedTrailingIconColor = Neutral800,
            focusedTrailingIconColor = Neutral800,
            unfocusedPlaceholderColor = Neutral800,
            focusedPlaceholderColor = Neutral800,
            unfocusedTextColor = Neutral800,
            focusedTextColor = Neutral900,
            unfocusedSupportingTextColor = Neutral800,
            errorBorderColor = Color.Transparent,
            errorContainerColor = containerColor,
        ),
        leadingIcon = leadingIcon,
        trailingIcon = {
            if (isVisible) {
                IconButton(onClick = { onPasswordToggle(false) }) {
                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = "visible",
                        tint = contentColor
                    )
                }
            } else {
                IconButton(onClick = { onPasswordToggle(true) }) {
                    Icon(
                        imageVector = Icons.Default.VisibilityOff,
                        contentDescription = "not visible",
                        tint = contentColor
                    )
                }
            }
        },
        placeholder = {
            Text(text = label, fontFamily = PoppinsFamily(), color = contentColor)
        },
        visualTransformation = if (isVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password
        ),
    )
}