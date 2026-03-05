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
    val TextSecondary = Color(0xFF757575)
    val White = Color(0xFFFFFFFF)
    val PrimaryButtonColor = Color(0xFF47734D)
    val PrimaryPink = Color(0xFFFF2D55)
    val SuccessGreen = Color(0xFF4CAF50)

    val Blue = Color(0XFF1F41BB)
    val Black = Color(0XFF000000)
    val Red = Color(0xFFFF0000)
    val Gray = Color(0xFF888888)
    val DividerGray = Color(0xFFEAEAEA)
    val LightGray = Color(0xFFCCCCCC)

    val CardBg = Color(0xFFFFFFFF)

    val PrimaryPinkDark = Color(0xFFE63A77)
    val SoftPink = Color(0xFFFF7BA8)
    val RosePink = Color(0xFFFF5C93)

    val RoyalPurple = Color(0xFF6C5CE7)
    val Violet = Color(0xFF7C3AED)
    val Lavender = Color(0xFFA78BFA)
    val DeepIndigo = Color(0xFF3730A3)

    val OceanBlue = Color(0xFF0EA5E9)
    val SkyBlue = Color(0xFF38BDF8)
    val ElectricBlue = Color(0xFF2563EB)
    val LinkedInBlue = Color(0xFF0A66C2)
    val SoftBlue = Color(0xFF60A5FA)

    val Emerald = Color(0xFF10B981)
    val MintGreen = Color(0xFF34D399)
    val ForestGreen = Color(0xFF166534)
    val SoftGreen = Color(0xFF4CAF50)

    val Amber = Color(0xFFF59E0B)
    val SoftYellow = Color(0xFFFACC15)
    val GoldenYellow = Color(0xFFEAB308)
    val PremiumGold = Color(0xFFD4AF37)
    val WarmOrange = Color(0xFFFB923C)

    val ErrorRed = Color(0xFFEF4444)
    val Crimson = Color(0xFFDC2626)
    val SoftRed = Color(0xFFF87171)

    val BorderGray = Color(0xFFE5E7EB)

    val TextGray = Color(0xFF757575)
    val DarkGray = Color(0xFF424242)
    val MutedGray = Color(0xFF9CA3AF)

    val DarkBackground = Color(0xFF0F172A)
    val DarkSurface = Color(0xFF111827)
    val CardDark = Color(0xFF1E293B)
    val DarkBorder = Color(0xFF374151)

}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    content()
}
