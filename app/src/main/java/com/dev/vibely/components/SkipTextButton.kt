package com.dev.vibely.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.dev.vibely.ui.theme.Poppins

@Composable
fun SkipTextButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Text(
        "Skip",
        color = AppColors.primaryButtonColor,
        modifier = modifier
            .clickDebounce {
                onClick()
            },
        fontFamily = Poppins,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp
    )
}