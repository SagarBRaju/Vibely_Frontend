package com.dev.vibely.screens.faqs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.logo.AppLogo
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText

@Composable
fun HelpScreen() {
    val faqs = FaqRepository.getFaqs()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {

       AppBackButton(
           showText = true
       )

        Spacer(modifier = Modifier.height(16.dp))

        AppHeading("Help & Support")

        Spacer(modifier = Modifier.height(16.dp))

        AppText("Frequently Asked Questions")

        Spacer(modifier = Modifier.height(8.dp))

        faqs.forEach {
            FaqExpandableItem(
                question = it.question,
                answer = it.answer
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        AppHeading("Need more help?")

        Spacer(modifier = Modifier.height(8.dp))

        AppText(
            text = "Contact Support",
            modifier = Modifier.clickDebounce {
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        AppText(
            text = "Email: support@vibely.com",
            modifier = Modifier.clickDebounce {
            }
        )
    }
}