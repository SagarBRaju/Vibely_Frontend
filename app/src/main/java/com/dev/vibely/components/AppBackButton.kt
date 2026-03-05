package com.dev.vibely.components

import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.text.AppText

@Composable
fun AppBackButton(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
    onClick: (() -> Unit)? = null,
    showText: Boolean = false,
    text: String = "Back",
    tint: Color = Color.Black,
    iconSize: Int = 24,
    showHelp: Boolean = false,
    onHelpClick: (() -> Unit)? = null
) {

    val dispatcher =
        LocalOnBackPressedDispatcherOwner.current
            ?.onBackPressedDispatcher

    val handleBackClick = {
        if (onClick != null) {
            onClick()
        } else {
            dispatcher?.onBackPressed()
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(paddingValues),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            AppIcon(
                icon = Icons.Outlined.ArrowBack,
                contentDescription = null,
                modifier = Modifier
                    .size(iconSize.dp)
                    .clickDebounce { handleBackClick() },
                tint = tint
            )

            if (showText) {
                Spacer(modifier = Modifier.width(6.dp))

                AppText(
                    text = text,
                    fontSize = 14,
                    color = tint
                )
            }
        }

        if (showHelp) {
            AppIcon(
                icon = Icons.Outlined.HelpOutline,
                contentDescription = "Help",
                modifier = Modifier
                    .size(22.dp)
                    .clickDebounce { onHelpClick?.invoke() },
                tint = tint
            )
        }
    }
}