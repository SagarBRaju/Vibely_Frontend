package com.dev.vibely.screens.legal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText
import com.dev.vibely.navigation.Routes

@Composable
fun LegalScreen(
    navHostController: NavHostController,
) {
    val type =
        navHostController.previousBackStackEntry
            ?.savedStateHandle
            ?.get<String>("termType")

    val title = type?.let { LegalContentProvider.getTitle(it) }
    val sections = LegalContentProvider.getSections(type)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.AppBg)
    ) {

        AppBackButton(
            showText = true,
            showHelp = true,
            onHelpClick = {
                navHostController.navigate(Routes.FAQ_AND_HELP)
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    AppColors.White,
                    RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                )
                .padding(horizontal = 24.dp, vertical = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {

            if (title != null) {
                AppHeading(title)
            }

            Spacer(modifier = Modifier.height(8.dp))

            AppText(
                text = "Last updated: March 2026",
                fontSize = 12,
                color = AppColors.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            HorizontalDivider(color = AppColors.DividerGray)

            sections?.forEach {

                SectionTitle(it.title)

                SectionBody(it.body)
            }

            Spacer(modifier = Modifier.weight(1f))

            AppText(text = "support@vibely.com",Modifier.align(Alignment.CenterHorizontally))

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun SectionTitle(text: String) {

    Spacer(modifier = Modifier.height(16.dp))

    AppText(
        text = text,
        fontSize = 16,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(6.dp))
}

@Composable
fun SectionBody(text: String) {

    AppText(
        text = text,
        fontSize = 14,
        color = AppColors.DarkGray
    )
}