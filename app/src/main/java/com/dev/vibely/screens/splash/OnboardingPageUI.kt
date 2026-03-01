package com.dev.vibely.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.screens.splash.model.OnboardingPage
import com.dev.vibely.ui.theme.Poppins

@Composable
fun OnboardingPageUI(
    page: OnboardingPage
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
    ) {
        Image(
            painter = painterResource(id = page.image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 50.dp)
                .align(Alignment.CenterHorizontally)
                .height(300.dp),
            contentScale = ContentScale.Crop,
        )

        Text(
            page.title,
            color = AppColors.Text1,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(start = 20.dp)
                .clickDebounce {
                },
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontSize = page.titleFontSize.sp
        )

        Text(
            page.description,
            color = AppColors.Text1,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(start = 28.dp, bottom = 30.dp)
                .clickDebounce {
                },
            fontFamily = Poppins,
            fontSize = page.descFontSize.sp,
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}