package com.dev.vibely.components.password

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.text.AppText

@Composable
fun PasswordValidationView(
    state: PasswordValidationState
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.fillMaxWidth()
    ) {

        ElegantValidationItem("Minimum 8 characters", state.hasMinLength)
        ElegantValidationItem("Uppercase letter", state.hasUppercase)
        ElegantValidationItem("Number", state.hasNumber)
        ElegantValidationItem("Special character", state.hasSpecialChar)
    }
}

@Composable
private fun ElegantValidationItem(
    text: String,
    isValid: Boolean
) {

    val animatedColor by animateColorAsState(
        targetValue = if (isValid)
            Color(0xFF1B5E20)     // deep subtle green
        else
            Color(0xFF9E9E9E),    // soft gray
        animationSpec = tween(250),
        label = "elegantValidation"
    )

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        if (isValid) {
            androidx.compose.material3.Icon(
                imageVector = Icons.Rounded.Check,
                contentDescription = null,
                tint = animatedColor,
                modifier = Modifier.size(14.dp)
            )

            Spacer(modifier = Modifier.width(6.dp))
        } else {
            Spacer(modifier = Modifier.width(20.dp))
        }

        AppText(
            text = text,
            fontSize = 13,
            color = animatedColor
        )
    }
}