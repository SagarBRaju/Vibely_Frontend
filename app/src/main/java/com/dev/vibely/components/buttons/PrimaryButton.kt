package com.dev.vibely.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.text.AppText

@Composable
fun PrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    backgroundColor: Color = AppColors.PrimaryButtonColor,
    contentColor: Color = Color.White,
    cornerRadius: Int = 50,
    content: @Composable () -> Unit
) {

    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .height(55.dp),
        shape = RoundedCornerShape(cornerRadius.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = contentColor,
            disabledContainerColor = backgroundColor.copy(alpha = 0.5f),
            disabledContentColor = contentColor.copy(alpha = 0.5f)
        )
    ) {
        content()
    }
}

@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(
            1.dp,
            AppColors.PrimaryPink
        )
    ) {

        AppText(
            text = text,
            color = AppColors.PrimaryPink
        )
    }
}

@Composable
fun TextActionButton(
    text: String,
    onClick: () -> Unit
) {

    TextButton(onClick = onClick) {
        AppText(
            text = text,
            color = AppColors.PrimaryPink
        )
    }
}

@Composable
fun IconActionButton(
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {

    IconButton(onClick = onClick) {
        icon()
    }
}

@Composable
fun LoadingButton(
    text: String,
    loading: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Button(
        onClick = onClick,
        enabled = !loading,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = AppColors.PrimaryPink
        )
    ) {

        if (loading) {
            CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 2.dp,
                modifier = Modifier.size(18.dp)
            )
        } else {
            AppText(
                text = text,
                color = Color.White
            )
        }
    }
}