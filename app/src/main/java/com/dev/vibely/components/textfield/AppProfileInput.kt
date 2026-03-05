package com.dev.vibely.components.textfield

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.text.AppText

@Composable
fun AppProfileInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean = true,
    error: String? = null
) {

    Column {

        AppText(
            text = label,
            fontSize = 12,
            color = AppColors.Gray
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = AppColors.PrimaryPink,
                unfocusedIndicatorColor = Color(0xFFE0E0E0),
                disabledIndicatorColor = Color(0xFFE0E0E0),
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent
            )
        )

        error?.let {

            Spacer(modifier = Modifier.height(4.dp))

            AppText(
                text = it,
                fontSize = 11,
                color = Color.Red
            )
        }
    }
}