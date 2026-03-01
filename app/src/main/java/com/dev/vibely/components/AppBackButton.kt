package com.dev.vibely.components

import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.text.AppText

@Composable
fun AppBackButton(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    showText: Boolean = false,
    text: String = "Back",
    tint: Color = Color.Black,
    iconSize: Int = 24
) {

    val dispatcher =
        LocalOnBackPressedDispatcherOwner.current
            ?.onBackPressedDispatcher


    val handleClick = {
        if (onClick != null) {
            onClick()
        } else {
            dispatcher?.onBackPressed()
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, top = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Outlined.ArrowBack,
            contentDescription = null,
            modifier = Modifier
                .size(20.dp)
                .clickDebounce { handleClick() }
        )

        Spacer(modifier = Modifier.width(6.dp))
        if (showText) {
            AppText(
                text = "Back",
                fontSize = 14
            )
        }
    }
}