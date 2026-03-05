package com.dev.vibely.screens.profile

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dev.chatapp.R
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.buttons.PrimaryButton
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.imageicon.AppImage
import com.dev.vibely.components.text.AppText
import com.dev.vibely.navigation.Routes
import com.dev.vibely.viewmodel.base.AppSharedViewModel

@SuppressLint("UnrememberedGetBackStackEntry")
@Composable
fun ProfileScreen(
    navHostController: NavHostController,
    name: String = "Alex Marshall",
    onLogout: () -> Unit = {},
) {
    val sharedVm: AppSharedViewModel =
        viewModel(navHostController.getBackStackEntry("root_graph"))
    val profile by sharedVm.profileState.collectAsState()
    println(profile?.email)

    val menuItems = listOf(
        ProfileMenu(Icons.Outlined.Settings, "Settings"),
        ProfileMenu(Icons.Outlined.Person, "Friends"),
        ProfileMenu(Icons.Outlined.Group, "New Group"),
        ProfileMenu(Icons.Outlined.SupportAgent, "Support"),
        ProfileMenu(Icons.Outlined.Share, "Share App"),
        ProfileMenu(Icons.Outlined.Info, "About Us"),
        ProfileMenu(
            icon = Icons.Outlined.Logout,
            title = "Logout",
            isLogout = true,
            onClick = onLogout
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.AppBg)
    ) {

        AppBackButton(showText = true)

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    AppColors.White,
                    RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(36.dp))

            AppImage(
                model = R.drawable.main_chat_bg,
                contentDescription = null,
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(20.dp))

            AppText(
                text = name,
                fontSize = 22,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            profile?.let {
                AppText(
                    text = it.email,
                    fontSize = 14,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            PrimaryButton(
                onClick = {
                    navHostController.navigate(Routes.EDIT_PROFILE)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                cornerRadius = 14,
                backgroundColor = AppColors.PrimaryPink
            ) {
                AppText(
                    text = "Edit Profile",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            HorizontalDivider(
                thickness = 1.dp,
                color = AppColors.DividerGray
            )

            Spacer(modifier = Modifier.height(16.dp))

            menuItems.forEachIndexed { index, item ->

                ProfileMenuItem(
                    icon = item.icon,
                    title = item.title,
                    isLogout = item.isLogout,
                    onClick = item.onClick
                )

                if (index != menuItems.lastIndex) {
                    HorizontalDivider(
                        thickness = 0.6.dp,
                        color = AppColors.DividerGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun ProfileMenuItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    isLogout: Boolean,
    onClick: () -> Unit
) {

    val contentColor = if (isLogout) Color(0xFFE53935) else Color.Black

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickDebounce { onClick() }
            .padding(vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        AppIcon(
            icon = icon,
            contentDescription = null,
            tint = contentColor
        )

        Spacer(modifier = Modifier.width(18.dp))

        AppText(
            text = title,
            fontSize = 16,
            color = contentColor
        )
    }
}