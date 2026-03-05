package com.dev.vibely.screens.faqs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText

@Composable
fun HelpScreen() {

    val faqs = FaqRepository.getFaqs()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.AppBg)
    ) {

        AppBackButton(showText = true)

        Spacer(modifier = Modifier.height(10.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    AppColors.White,
                    RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 28.dp)
        ) {

            AppHeading("Help & Support")

            Spacer(modifier = Modifier.height(8.dp))

            AppText(
                text = "Everything you need to know about Vibely.",
                fontSize = 14,
                color = Color(0xFF757575)
            )

            Spacer(modifier = Modifier.height(28.dp))

            HorizontalDivider(
                thickness = 0.8.dp,
                color = AppColors.DividerGray
            )

            Spacer(modifier = Modifier.height(24.dp))

            AppText(
                text = "Frequently Asked Questions",
                fontSize = 15,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(16.dp))

            faqs.forEachIndexed { index, faq ->

                FaqExpandableItem(
                    question = faq.question,
                    answer = faq.answer
                )

                if (index != faqs.lastIndex) {
                    HorizontalDivider(
                        thickness = 0.6.dp,
                        color = AppColors.DividerGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            HorizontalDivider(
                thickness = 0.8.dp,
                color = AppColors.DividerGray
            )

            Spacer(modifier = Modifier.height(28.dp))

            AppText(
                text = "Still need help?",
                fontSize = 16,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            AppText(
                text = "Our support team is happy to assist you.",
                fontSize = 14,
                color = AppColors.TextSecondary
            )

            Spacer(modifier = Modifier.height(20.dp))

            AppText(
                text = "Contact Support",
                fontSize = 15,
                fontWeight = FontWeight.Medium,
                color = AppColors.PrimaryPink,
                modifier = Modifier.clickDebounce { }
            )

            Spacer(modifier = Modifier.height(6.dp))

            AppText(
                text = "support@vibely.com",
                fontSize = 14,
                color = AppColors.TextSecondary,
                modifier = Modifier.clickDebounce { }
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}