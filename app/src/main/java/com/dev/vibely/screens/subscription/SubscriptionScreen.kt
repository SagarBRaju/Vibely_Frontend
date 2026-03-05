package com.dev.vibely.screens.subscription

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.buttons.PrimaryButton
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.text.AppText
import com.dev.vibely.navigation.Routes
import com.dev.vibely.screens.legal.LegalType

data class SubscriptionPlan(
    val name: String,
    val description: String,
    val monthlyPrice: String,
    val yearlyPrice: String
)

@Composable
fun SubscriptionScreen(
    navHostController: NavHostController
) {
    var yearly by remember { mutableStateOf(false) }
    var selectedPlan by remember { mutableStateOf<SubscriptionPlan?>(null) }

    val plans = listOf(
        SubscriptionPlan("Starter", "Basic access", "$9", "$79"),
        SubscriptionPlan("Pro", "Advanced networking", "$19", "$149"),
        SubscriptionPlan("Elite", "Full premium experience", "$39", "$299")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.White)
    ) {

        AppBackButton(showText = true)

        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {

            Spacer(modifier = Modifier.height(16.dp))

            CurrentPlanCard()

            Spacer(Modifier.height(24.dp))

            AppText(
                text = "Upgrade Your Experience",
                fontSize = 26,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(Modifier.height(6.dp))

            AppText(
                text = "Unlock premium networking, exclusive communities, and advanced discovery.",
                fontSize = 13,
                color = AppColors.Gray,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(Modifier.height(20.dp))

            BillingToggle(
                yearly = yearly,
                onToggle = { yearly = it },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(Modifier.height(24.dp))

            plans.forEach { plan ->

                PremiumSubscriptionCard(
                    plan = plan,
                    yearly = yearly,
                    selected = selectedPlan == plan,
                    onSelect = { selectedPlan = plan }
                )

                Spacer(Modifier.height(14.dp))
            }

            Spacer(Modifier.height(20.dp))

            selectedPlan?.let {

                AppText(
                    text = "Selected Plan: ${it.name}",
                    fontSize = 14,
                    color = AppColors.PrimaryPink,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(Modifier.height(10.dp))
            }

            PrimaryButton(
                onClick = {
                    navHostController.navigate(Routes.SUBSCRIPTION_DETAILS_SCREEN)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                cornerRadius = 14,
                backgroundColor = AppColors.GoldenYellow.copy(0.7f)

            ) {
                AppText(
                    text = "Buy Subscription",
                    color = Color.White,
                    fontSize = 16
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            PaymentAndSubscriptionTerms(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                navHostController = navHostController
            )
        }
    }
}

@Composable
fun CurrentPlanCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {

        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(Modifier.weight(1f)) {

                AppText(
                    text = "Current Plan",
                    fontSize = 12,
                    color = Color.Gray
                )

                Spacer(Modifier.height(4.dp))

                AppText(
                    text = "Free Plan",
                    fontSize = 18,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .background(
                        Color(0xFFEAEAEA),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {

                AppText("Active", fontSize = 12)
            }
        }
    }
}

@Composable
fun BillingToggle(
    yearly: Boolean,
    onToggle: (Boolean) -> Unit,
    modifier: Modifier
) {

    Row(
        modifier = modifier
            .background(
                Color(0xFFF2F2F2),
                RoundedCornerShape(30.dp)
            )
            .padding(4.dp)
    ) {

        ToggleButton(
            title = "Monthly",
            selected = !yearly
        ) { onToggle(false) }

        ToggleButton(
            title = "Yearly",
            selected = yearly
        ) { onToggle(true) }
    }
}

@Composable
fun ToggleButton(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(30.dp))
            .background(
                if (selected) AppColors.SoftYellow else Color.Transparent
            )
            .clickDebounce { onClick() }
            .padding(horizontal = 18.dp, vertical = 8.dp)
    ) {

        AppText(
            text = title,
            color = if (selected) Color.White else Color.Black
        )
    }
}

@Composable
fun PremiumSubscriptionCard(
    plan: SubscriptionPlan,
    yearly: Boolean,
    selected: Boolean,
    onSelect: () -> Unit
) {

    val price = if (yearly) plan.yearlyPrice else plan.monthlyPrice

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(20.dp)
            )
            .clickDebounce { onSelect() }
            .border(
                width = if (selected) 2.dp else 1.dp,
                color = if (selected) AppColors.PrimaryPink else AppColors.White,
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.White)
    ) {

        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(Modifier.weight(1f)) {

                AppText(
                    text = plan.name,
                    fontSize = 18,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(4.dp))

                AppText(
                    text = plan.description,
                    fontSize = 12,
                    color = Color.Gray
                )
            }

            AppText(
                text = price,
                fontSize = 22,
                fontWeight = FontWeight.Bold,
                color = AppColors.PrimaryPink
            )
        }
    }
}