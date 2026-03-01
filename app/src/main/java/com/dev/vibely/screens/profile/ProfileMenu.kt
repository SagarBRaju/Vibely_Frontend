package com.dev.vibely.screens.profile

import androidx.compose.ui.graphics.vector.ImageVector

data class ProfileMenu(
    val icon: ImageVector,
    val title: String,
    val isLogout: Boolean = false,
    val onClick: () -> Unit = {}
)
