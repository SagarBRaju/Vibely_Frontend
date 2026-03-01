package com.dev.vibely.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

object AppColors {
    val Primary = Color(0xFF6C63FF)
    val Background = Color(0xFF0F2027)
    val Glass = Color.White.copy(.08f)
    val Text = Color.White
    val SubText = Color.White.copy(.7f)

    val AppBg = Color(0XFFE7E8E3)
    val Text1 = Color(0xFF2D6936)
    val White = Color(0xFFFFFFFF)
    val primaryButtonColor = Color(0xFF47734D)
    val PrimaryPink = Color(0xFFFF2D55)
    val Blue = Color(0XFF1F41BB)
    val Black = Color(0XFF000000)

}

object AppShapes {
    fun field(radius: Int = 14) = RoundedCornerShape(radius.dp)
    fun button(radius: Int = 18) = RoundedCornerShape(radius.dp)
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    content()
}
