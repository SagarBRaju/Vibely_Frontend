package com.dev.vibely.screens.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.PrivacyTip
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.chatapp.R
import com.dev.vibely.components.*
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.imageicon.AppImage
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText

@Composable
fun AboutAppScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.White)
    ) {

        AppBackButton(showText = true)

        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {

            Spacer(Modifier.height(10.dp))

            PremiumHeroSection()

            Spacer(Modifier.height(28.dp))

            PremiumAboutCard()

            Spacer(Modifier.height(26.dp))

            PremiumFeatures()

            Spacer(Modifier.height(26.dp))

            PremiumSupport()

            Spacer(Modifier.height(30.dp))

            VersionFooter()

            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
fun PremiumHeroSection() {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        Box(
            modifier = Modifier
                .size(110.dp)
                .shadow(18.dp, CircleShape)
        ) {

            AppImage(
                model = R.drawable.main_chat_bg,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White, CircleShape)
            )
        }

        Spacer(Modifier.height(14.dp))

        AppHeading("Vibely")

        Spacer(Modifier.height(6.dp))

        AppText(
            text = "Find people who share your interests",
            fontSize = 14,
            color = AppColors.Gray
        )
    }
}

@Composable
fun PremiumAboutCard() {

    Card(
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(10.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.White)
    ) {

        Column(
            modifier = Modifier.padding(22.dp)
        ) {

            AppHeading("About Vibely")

            Spacer(Modifier.height(12.dp))

            AppText(
                text =
                "Vibely is a modern social platform designed to connect people based on shared interests and passions. Discover communities, build relationships, and engage in meaningful conversations.",
                fontSize = 14,
                color = AppColors.Gray
            )
        }
    }
}

@Composable
fun PremiumFeatures() {
    Column {

        AppHeading("Why Vibely")

        Spacer(Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            FeatureCard(
                title = "Communities",
                value = "500+",
                modifier = Modifier.weight(1f)
            )

            FeatureCard(
                title = "Users",
                value = "10K+",
                modifier = Modifier.weight(1f)
            )

            FeatureCard(
                title = "Rating",
                value = "4.8★",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
            .height(95.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 14.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AppText(
                text = value,
                fontSize = 20
            )

            Spacer(Modifier.height(6.dp))

            AppText(
                text = title,
                fontSize = 12,
                color = AppColors.Gray
            )
        }
    }
}

@Composable
fun PremiumSupport() {

    Card(
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.White)
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            AppHeading("Support & Links")

            Spacer(Modifier.height(14.dp))

            SupportItem(Icons.Outlined.Email, "support@vibely.com")

            HorizontalDivider()

            SupportItem(Icons.Outlined.Language, "www.vibely.com")

            HorizontalDivider()

            SupportItem(Icons.Outlined.SupportAgent, "Help Center")

            HorizontalDivider()

            SupportItem(Icons.Outlined.PrivacyTip, "Privacy Policy")
        }
    }
}

@Composable
fun SupportItem(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        AppIcon(icon, null)

        Spacer(Modifier.width(14.dp))

        AppText(
            text = text,
            fontSize = 14
        )
    }
}

@Composable
fun VersionFooter() {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        HorizontalDivider(color = AppColors.DividerGray)

        Spacer(Modifier.height(16.dp))

        AppText(
            text = "Version 1.0.0",
            fontSize = 12,
            color = AppColors.Gray
        )

        Spacer(Modifier.height(4.dp))

        AppText(
            text = "© 2026 Vibely Inc.",
            fontSize = 12,
            color = AppColors.Gray
        )
    }
}