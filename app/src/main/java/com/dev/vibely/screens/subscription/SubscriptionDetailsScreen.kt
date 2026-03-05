package com.dev.vibely.screens.subscription

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.text.AppText
import com.dev.vibely.navigation.Routes
import com.dev.vibely.screens.legal.LegalType

@Composable
fun SubscriptionDetailsScreen(
    navHostController: NavHostController,
    packageName: String = "Premium Plan",
    price: String = "$49"
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.White)
    ) {

        AppBackButton(showText = true)

        SubscriptionHeroSection(packageName, price)

        Spacer(modifier = Modifier.height(20.dp))

        AppText(
            text = "What you'll get",
            fontSize = 18,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        FeatureItem("Unlimited communities access")
        FeatureItem("Advanced discovery algorithm")
        FeatureItem("Exclusive premium groups")
        FeatureItem("Priority customer support")
        FeatureItem("Ad-free experience")

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.GoldenYellow.copy(0.7f)
            )
        ) {

            AppText(
                text = "Buy Subscription",
                color = Color.White,
                fontSize = 16,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        PaymentAndSubscriptionTerms(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            navHostController = navHostController
        )
    }
}

@Composable
fun SubscriptionHeroSection(
    packageName: String,
    price: String
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.GoldenYellow)
            .padding(vertical = 36.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AppText(
                text = packageName,
                fontSize = 30,
                fontWeight = FontWeight.ExtraBold,
                color = AppColors.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            AppText(
                text = price,
                fontSize = 50,
                fontWeight = FontWeight.ExtraBold,
                color = AppColors.White
            )

            Spacer(modifier = Modifier.height(4.dp))

            AppText(
                text = "per month",
                fontSize = 13,
                color = AppColors.White.copy(alpha = 0.8f),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun FeatureItem(
    text: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = AppColors.PrimaryPink
        )

        Spacer(modifier = Modifier.width(12.dp))

        AppText(
            text = text,
            fontSize = 14
        )
    }
}

@Composable
fun PaymentAndSubscriptionTerms(
    modifier: Modifier,
    navHostController: NavHostController
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
    ) {

        AppText(
            text = "Subscription Terms",
            color = AppColors.PrimaryPink,
            modifier = Modifier.clickDebounce {
                navHostController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("termType", LegalType.SUBSCRIPTION_TERMS.name)
                navHostController.navigate(Routes.TERMS_AND_CONDITIONS)
            }
        )

        AppText("  •  ")

        AppText(
            text = "Payment Policy",
            color = AppColors.PrimaryPink,
            modifier = Modifier.clickDebounce {
                navHostController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("termType", LegalType.PAYMENT_POLICY.name)
                navHostController.navigate(Routes.TERMS_AND_CONDITIONS)
            }
        )
    }


    Spacer(modifier = Modifier.height(26.dp))
}