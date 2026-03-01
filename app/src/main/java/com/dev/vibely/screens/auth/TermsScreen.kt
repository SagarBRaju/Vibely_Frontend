package com.dev.vibely.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText

@Composable
fun TermsScreen(navHostController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.AppBg)
            .padding(24.dp)
    ) {


        AppBackButton(showText = true)

        Spacer(modifier = Modifier.height(16.dp))

        AppHeading("Terms & Conditions")

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {

            AppText(
                text =
                "Your terms and conditions content goes here.\n\n" +
                        "Example:\n\n" +
                        "1. You agree to use this app properly.\n" +
                        "2. Your data will be secure.\n" +
                        "3. etc..."
            )
        }
    }
}