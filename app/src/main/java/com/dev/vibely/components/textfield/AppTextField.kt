package com.dev.vibely.components.textfield

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.text.AppText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    isPasswordField: Boolean = false,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    isError: Boolean = false,
    singleLine: Boolean = true,
    maxLines: Int = 1,
    minLines: Int = 1,
    textStyle: TextStyle = TextStyle.Default,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    supportingText: (@Composable () -> Unit)? = null,
    prefix: (@Composable () -> Unit)? = null,
    suffix: (@Composable () -> Unit)? = null,
    shape: RoundedCornerShape = RoundedCornerShape(12.dp)

) {

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    val transformation =
        if (isPasswordField && !passwordVisible)
            PasswordVisualTransformation()
        else
            VisualTransformation.None

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        readOnly = readOnly,
        isError = isError,
        singleLine = singleLine,
        maxLines = maxLines,
        minLines = minLines,
        textStyle = textStyle,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        visualTransformation = transformation,
        leadingIcon = leadingIcon,
        trailingIcon = {
            if (isPasswordField) {
                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Icon(
                        imageVector =
                        if (passwordVisible)
                            Icons.Default.Visibility
                        else
                            Icons.Default.VisibilityOff,
                        contentDescription =
                        if (passwordVisible)
                            "Hide password"
                        else
                            "Show password"
                    )
                }
            } else {

                trailingIcon?.invoke()
            }
        },
        supportingText = supportingText,
        prefix = prefix,
        suffix = suffix,
        shape = shape,
        label = label?.let {
            { AppText(text = it, fontSize = 14) }
        },
        placeholder = placeholder?.let {
            { AppText(text = it, fontSize = 14, color = Color.Gray) }
        },
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedBorderColor =
            if (isError) Color.Red else Color(0xFFFF2D55),
            unfocusedBorderColor =
            if (isError) Color.Red else Color.LightGray,
            errorBorderColor = Color.Red,
            cursorColor = Color(0xFFFF2D55),
            focusedLabelColor = Color(0xFFFF2D55)
        )
    )
}