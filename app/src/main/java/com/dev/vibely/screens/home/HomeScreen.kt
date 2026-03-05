package com.dev.vibely.screens.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.chatapp.R
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.imageicon.AppImage
import com.dev.vibely.components.text.AppText
import com.dev.vibely.navigation.Routes

@Composable
fun HomeScreen(
    navController: NavHostController
) {

    Scaffold(
        topBar = {
            PremiumHomeHeader()
        },
        bottomBar = {
            PremiumBottomNavigation(navController)
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .background(AppColors.White)
        ) {

            item { Spacer(Modifier.height(16.dp)) }

            item { HeroBannerCarousel(navController) }

            item { Spacer(Modifier.height(20.dp)) }

            item {
                ProfileCompletionCard(
                    percentage = 60,
                    onClick = {
                        navController.navigate(Routes.PROFILE)
                    }
                )
            }

            item { Spacer(Modifier.height(24.dp)) }

            item { Spacer(Modifier.height(24.dp)) }

            item { SuggestedGroupsSection(navController) }

            item { Spacer(Modifier.height(24.dp)) }

            item { SuggestedPeopleSection(navController) }

            item { Spacer(Modifier.height(40.dp)) }
        }
    }
}

@Composable
fun PremiumHomeHeader() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(modifier = Modifier.weight(1f)) {

            AppText(
                text = "Discover",
                fontSize = 22,
                fontWeight = FontWeight.Bold
            )

            AppText(
                text = "Find communities you love",
                fontSize = 12,
                color = Color.Gray
            )
        }

        AppImage(
            model = R.drawable.main_chat_bg,
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HeroBannerCarousel(
    navController: NavHostController
) {

    val banners = listOf(
        R.drawable.banner1,
        R.drawable.banner2,
        R.drawable.banner3,
        R.drawable.banner4
    )

    val pagerState = rememberPagerState(
        pageCount = { banners.size }
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        HorizontalPager(
            state = pagerState,
            pageSpacing = 14.dp,
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) { page ->

            BannerCard(
                image = banners[page],
                onClick = {
                    navController.navigate(Routes.SUBSCRIPTION_SCREEN)
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.Center
        ) {

            repeat(banners.size) { index ->

                val color =
                    if (pagerState.currentPage == index)
                        AppColors.PrimaryPink
                    else
                        Color(0xFFEAEAEA)

                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(color)
                )
            }
        }
    }
}

@Composable
fun BannerCard(
    image: Int,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickDebounce { onClick() }
            .height(170.dp)
            .clip(RoundedCornerShape(22.dp))
    ) {

        AppImage(
            model = image,
            modifier = Modifier.fillMaxSize(),
            contentDescription = null
        )
    }
}

@Composable
fun ProfileCompletionCard(
    percentage: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickDebounce { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(AppColors.PrimaryPink.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(
                    icon = Icons.Outlined.Person,
                    contentDescription = null,
                    tint = AppColors.PrimaryPink
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                AppText(
                    text = "Complete your profile",
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(6.dp))

                LinearProgressIndicator(
                    progress = { percentage / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50)),
                    color = AppColors.PrimaryPink,
                    trackColor = Color(0xFFEAEAEA),
                )

                Spacer(Modifier.height(6.dp))

                AppText(
                    text = "$percentage% completed",
                    fontSize = 12,
                    color = Color(0xFF757575)
                )
            }

            Spacer(Modifier.width(10.dp))

            AppText(
                text = "Finish",
                color = AppColors.PrimaryPink,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun SuggestedGroupsSection(
    navController: NavHostController,
    showSeeAll: Boolean = true
) {

    Column {

        SectionHeader(
            "Suggested Groups",
            onSeeAllClick = {
                navController.navigate(Routes.SEARCH_SCREEN)
            },
            showSeeAll = showSeeAll
        )

        Spacer(Modifier.height(16.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(5) {
                GroupCard()
            }
        }
    }
}

@Composable
fun GroupCard() {
    Card(
        modifier = Modifier
            .width(180.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Box {

                AppImage(
                    model = R.drawable.main_chat_bg,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                )
            }

            Spacer(Modifier.height(12.dp))

            AppText(
                text = "Design Club",
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(4.dp))

            AppText(
                text = "123 members",
                fontSize = 12,
                color = Color(0xFF757575)
            )

            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        AppColors.PrimaryPink.copy(alpha = 0.12f)
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {

                AppText(
                    text = "Join",
                    fontSize = 12,
                    color = AppColors.PrimaryPink
                )
            }
        }
    }
}

@Composable
fun SuggestedPeopleSection(
    navController: NavHostController,
    showSeeAll: Boolean = true
) {

    Column {

        SectionHeader(
            "Suggested People",
            onSeeAllClick = {
                navController.navigate(Routes.SEARCH_SCREEN)
            },
            showSeeAll = showSeeAll
        )

        Spacer(Modifier.height(16.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(6) {
                PersonCard()
            }
        }
    }
}

@Composable
fun PersonCard() {
    Card(
        modifier = Modifier
            .width(140.dp)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {

        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box {

                AppImage(
                    model = R.drawable.main_chat_bg,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                )
            }

            Spacer(Modifier.height(10.dp))

            AppText(
                text = "Alex Johnson",
                fontSize = 14,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(2.dp))

            AppText(
                text = "Product Designer",
                fontSize = 12,
                color = Color(0xFF757575)
            )

            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        AppColors.PrimaryPink.copy(alpha = 0.12f)
                    )
                    .clickDebounce { }
                    .padding(vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {

                AppText(
                    text = "Follow",
                    fontSize = 12,
                    color = AppColors.PrimaryPink,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    onSeeAllClick: () -> Unit,
    showSeeAll: Boolean
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        AppText(
            text = title,
            fontWeight = FontWeight.Bold,
            fontSize = 16
        )
        if (showSeeAll) {
            AppText(
                text = "See all",
                fontSize = 14,
                color = AppColors.PrimaryPink,
                modifier = Modifier.clickDebounce {
                    onSeeAllClick()
                }
            )
        }
    }
}

@Composable
fun PremiumBottomNavigation(
    navController: NavHostController
) {

    NavigationBar(
        tonalElevation = 6.dp,
        containerColor = Color.White
    ) {

        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = {
                AppIcon(
                    icon = Icons.Default.Home,
                    contentDescription = null
                )
            },
            label = {
                AppText("Home", fontSize = 10)
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate(Routes.SEARCH_SCREEN)
            },
            icon = {
                AppIcon(
                    icon = Icons.Default.Search,
                    contentDescription = null
                )
            },
            label = {
                AppText("Search", fontSize = 10)
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate(Routes.PROFILE)
            },
            icon = {
                AppIcon(
                    icon = Icons.Default.Person,
                    contentDescription = null
                )
            },
            label = {
                AppText("Profile", fontSize = 10)
            }
        )
    }
}