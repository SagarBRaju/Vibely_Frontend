package com.dev.vibely.components.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.dev.vibely.components.AppColors

@Composable
fun TitleText(
    text: String,
    modifier: Modifier = Modifier,
    fontSize: Int = 32
) {

    AppText(
        text = text,
        fontSize = fontSize,
        fontWeight = FontWeight.Bold,
        modifier = modifier
    )
}

@Composable
fun BodyText(text: String, modifier: Modifier = Modifier) {
    AppText(
        text = text,
        fontSize = 16,
        modifier = modifier
    )
}

@Composable
fun LinkText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color(0xFFFF2D55)
) {
    AppText(
        text = text,
        color = color,
        modifier = modifier
    )
}

@Composable
fun AppHeading(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColors.PrimaryPink
) {
    AppText(
        text = text,
        fontSize = 32,
        fontWeight = FontWeight.Bold,
        modifier = modifier,
        color = color
    )
}

@Composable
fun ErrorText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Red,
    fontWeight: FontWeight = FontWeight.Normal,
    fontSize: Int = 12
) {
    Text(
        text = text,
        color = color,
        fontSize = fontSize.sp,
        fontWeight = fontWeight,
        modifier = modifier
    )
}