package com.dev.vibely.components.loader

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.AppColors

@Composable
fun VibelyWaveLoader(
    modifier: Modifier = Modifier,
    barCount: Int = 5,
    barWidth: Int = 6,
    maxHeight: Int = 24,
    minHeight: Int = 8,
    color: Color = AppColors.Blue
) {

    val infiniteTransition =
        rememberInfiniteTransition(label = "")

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        repeat(barCount) { index ->

            val animation by infiniteTransition.animateFloat(
                initialValue = minHeight.toFloat(),
                targetValue = maxHeight.toFloat(),
                animationSpec = infiniteRepeatable(
                    animation = tween(
                        durationMillis = 500,
                        delayMillis = index * 100,
                        easing = FastOutSlowInEasing
                    ),
                    repeatMode = RepeatMode.Reverse
                ),
                label = ""
            )

            Box(
                modifier = Modifier
                    .width(barWidth.dp)
                    .height(animation.dp)
                    .background(
                        color,
                        RoundedCornerShape(50)
                    )
            )
        }
    }
}