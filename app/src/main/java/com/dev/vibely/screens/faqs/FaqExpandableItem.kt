package com.dev.vibely.screens.faqs

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.text.AppText

@Composable
fun FaqExpandableItem(
    question: String,
    answer: String
) {
    var expanded by remember {
        mutableStateOf(false)
    }

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .clickDebounce {
                expanded = !expanded
            }
            .animateContentSize()
            .padding(vertical = 12.dp)

    ) {
        Row {
            AppText(
                text = question,
            )
            Icon(
                imageVector =
                if (expanded)
                    Icons.Default.KeyboardArrowUp
                else
                    Icons.Default.KeyboardArrowDown,
                contentDescription = null
            )
        }

        if (expanded) {
            Spacer(modifier = Modifier.height(8.dp))
            AppText(
                text = answer,
                fontSize = 14
            )
        }
    }
}