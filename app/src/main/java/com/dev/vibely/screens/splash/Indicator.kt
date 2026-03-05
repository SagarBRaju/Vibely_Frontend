package com.dev.vibely.screens.splash

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.AppColors

@Composable
fun Indicator(
    pageCount: Int,
    currentPage: Int
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        horizontalArrangement = Arrangement.Center
    ) {

        repeat(pageCount) { index ->

            val isSelected = index == currentPage

            val width by animateDpAsState(
                targetValue = if (isSelected) 40.dp else 12.dp,
                animationSpec = tween(durationMillis = 500),
                label = "widthAnim"
            )

            val color by animateColorAsState(
                targetValue = if (isSelected)
                    Color(0xFF4A7C59)
                else
                    AppColors.LightGray,
                animationSpec = tween(durationMillis = 300),
                label = "colorAnim"
            )

            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .width(width)
                    .height(12.dp)
                    .background(
                        color = color,
                        shape = RoundedCornerShape(50)
                    )
            )
        }
    }
}