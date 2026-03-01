package com.dev.vibely.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.vibely.components.*

@Composable
fun HomeScreen(navController: NavHostController) {

    val isFirstTimeUser = remember { true }
    var selectedTab by remember { mutableIntStateOf(0) }
    Box(
        Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(AppColors.Background, Color(0xFF203A43), Color(0xFF2C5364))
                )
            )
    ) {
        Scaffold(
            bottomBar = {
                BottomBar(selectedTab) { selectedTab = it }
            },
            containerColor = Color.Transparent
        ) { padding ->

            Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(
                        Brush.verticalGradient(
                            listOf(AppColors.Background, Color(0xFF203A43), Color(0xFF2C5364))
                        )
                    )

            ) {

                when (selectedTab) {
                    0 ->{}
                    1 -> {}
                    2 -> Placeholder("Groups")
                    3 -> Placeholder("Activity")
                    4 ->{}
                }
            }
        }
    }
}


@Composable
fun BottomBar(
    selected: Int,
    onSelect: (Int) -> Unit
) {

    val items = listOf(
        Pair("Home", "🏠"),
        Pair("People", "👥"),
        Pair("Groups", "💬"),
        Pair("Activity", "⚡"),
        Pair("Profile", "👤")
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth(),
        color = AppColors.Background.copy(.85f),
        tonalElevation = 6.dp
    ) {

        Row(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            items.forEachIndexed { index, pair ->

                val isSelected = selected == index

                LinkedTab(
                    title = pair.first,
                    icon = pair.second,
                    selected = isSelected
                ) {
                    onSelect(index)
                }
            }
        }
    }
}

@Composable
private fun LinkedTab(
    title: String,
    icon: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (selected) AppColors.Primary.copy(.18f) else Color.Transparent,
        modifier = Modifier.clickDebounce {
            onClick()
        }
    ) {

        Column(
            modifier = Modifier
                .padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                icon,
                color = if (selected) AppColors.Primary else AppColors.SubText
            )

            Spacer(Modifier.height(2.dp))

            Text(
                title,
                color = if (selected) AppColors.Primary else AppColors.SubText
            )
        }
    }
}


@Composable
fun Placeholder(title: String) {

    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(title, color = AppColors.Text)
    }
}
