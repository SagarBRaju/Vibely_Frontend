package com.dev.vibely.screens.splash

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.dev.chatapp.R
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.SkipTextButton
import com.dev.vibely.components.buttons.PrimaryButton
import com.dev.vibely.navigation.Routes
import com.dev.vibely.screens.splash.model.OnboardingPage
import com.dev.vibely.ui.theme.Poppins
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(navController: NavHostController) {

    val pages = listOf(
        OnboardingPage(
            title = "Welcome",
            description = "we’re glad that that \nyou are here",
            image = R.drawable.main_chat_bg,
            buttonText = "Lets get started",
            titleFontSize = 50,
            descFontSize = 16
        ),
        OnboardingPage(
            title = "Discover Your Type Of Plant",
            description = "Tips N Tricks to grow a healthy plant",
            image = R.drawable.main_chat_bg,
            buttonText = "Continue",
            titleFontSize = 30,
            descFontSize = 16
        ),
        OnboardingPage(
            title = "Connect With Other Plant Lovers",
            description = "Join A Community",
            image = R.drawable.main_chat_bg,
            buttonText = "Create Account",
            titleFontSize = 30,
            descFontSize = 16
        )
    )

    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.AppBg)
    ) {

        SkipTextButton(
            onClick = {
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.SPLASH) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            },
            modifier = Modifier
                .align(Alignment.End)
                .padding(20.dp)
        )

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->

            OnboardingPageUI(page = pages[page])
        }

        PrimaryButton(
            onClick = {
                scope.launch {
                    if (pagerState.currentPage < pages.lastIndex) {
                        pagerState.animateScrollToPage(
                            pagerState.currentPage + 1
                        )
                    }else{
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(Routes.SPLASH) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                }
            },
            modifier = Modifier
                .padding(24.dp)
                .align(Alignment.End),
            cornerRadius = 10,
            backgroundColor = AppColors.primaryButtonColor
        ) {
            Text(
                pages[pagerState.currentPage].buttonText,
                color = AppColors.White,
                modifier = Modifier
                    .padding(top = 12.dp, end = 20.dp),
                fontFamily = Poppins,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp
            )

        }

        Indicator(
            pageCount = pages.size,
            currentPage = pagerState.currentPage
        )
    }
}