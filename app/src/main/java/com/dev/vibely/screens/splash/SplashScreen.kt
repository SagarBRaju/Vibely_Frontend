package com.dev.vibely.screens.splash


import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.chatapp.R
import com.dev.vibely.components.imageicon.AppImage
import com.dev.vibely.components.text.AppText
import com.dev.vibely.navigation.Routes
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavHostController
) {

    var startAnimation by remember {
        mutableStateOf(false)
    }

    val scaleAnim by animateFloatAsState(
        targetValue =
            if (startAnimation) 1f else 0.6f,
        animationSpec = tween(
            durationMillis = 800,
            easing = FastOutSlowInEasing
        ),
        label = "scale"
    )


    val alphaAnim by animateFloatAsState(
        targetValue =
            if (startAnimation) 1f else 0f,

        animationSpec = tween(
            durationMillis = 800
        ),

        label = "alpha"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2000)
        navController.navigate(Routes.ONBOARDING) {

            popUpTo(Routes.SPLASH) {
                inclusive = true
            }
        }
    }
    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),

        contentAlignment = Alignment.Center

    ) {
        Column(
            horizontalAlignment =
                Alignment.CenterHorizontally,
            verticalArrangement =
                Arrangement.Center
        ) {
            AppImage(
                model = R.drawable.main_chat_bg,
                modifier = Modifier
                    .size(200.dp)
                    .scale(scaleAnim)
                    .alpha(alphaAnim)
            )

            Spacer(modifier = Modifier.height(16.dp))

            AppText(
                text = "VIBELY",
                fontSize = 58,
                modifier = Modifier.alpha(alphaAnim),
                fontWeight = FontWeight.W700
            )
        }
    }
}