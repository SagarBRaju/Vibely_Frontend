package com.dev.vibely.components.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.dev.vibely.components.AppColors
import com.dev.vibely.ui.theme.Poppins

@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColors.Text1,
    fontSize: Int = 16,
    fontWeight: FontWeight = FontWeight.Normal,
    fontFamily: FontFamily = Poppins,
    textAlign: TextAlign = TextAlign.Center
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize.sp,
        fontWeight = fontWeight,
        fontFamily = fontFamily,
        textAlign = textAlign
    )
}