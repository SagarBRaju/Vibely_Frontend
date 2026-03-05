package com.dev.vibely.screens.search

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.loader.VibelyWaveLoader
import com.dev.vibely.components.text.AppText
import com.dev.vibely.components.textfield.SearchBar
import com.dev.vibely.screens.home.SuggestedGroupsSection
import com.dev.vibely.screens.home.SuggestedPeopleSection
import com.dev.vibely.util.Dimens
import com.dev.vibely.viewmodel.search.SearchViewModel

@Composable
fun SearchScreen(
    navHostController: NavHostController,
    vm: SearchViewModel = viewModel()
) {

    val state by vm.state.collectAsState()
    val showDiscovery = state.query.isBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.White),
    ) {

        AppBackButton(
            showText = true,
        )

        PremiumSearchBar(
            query = state.query,
            onChange = vm::onQueryChange
        )

        if (!showDiscovery) {
            Spacer(modifier = Modifier.height(16.dp))
            FilterChips(
                filters = state.filters,
                onFilterChange = vm::updateFilters,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (showDiscovery) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    SuggestedGroupsSection(
                        navController = navHostController,
                        showSeeAll = false
                    )
                }

                item {
                    SuggestedPeopleSection(
                        navHostController,
                        showSeeAll = false
                    )
                }

            } else {
                item {
                    when {
                        state.query.length < 3 -> {
                            Spacer(modifier = Modifier.height(30.dp))
                            AppText(
                                text = "Type at least 3 characters",
                                color = AppColors.Gray,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        }

                        state.isLoading -> {
                            Spacer(modifier = Modifier.height(30.dp))
                            VibelyWaveLoader(modifier = Modifier.align(Alignment.CenterHorizontally))
                        }

                        state.results.isEmpty() -> {
                            Spacer(modifier = Modifier.height(30.dp))
                            AppText(
                                text = "No results found",
                                color = AppColors.Gray,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        }

                        else -> {
                            Column {
                                state.results.forEach {
                                    SearchResultItem(it)
                                    HorizontalDivider(
                                        color = Color(0xFFEAEAEA)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun PremiumSearchBar(
    query: String,
    onChange: (String) -> Unit
) {
    SearchBar(
        hint = "Search people, communities...",
        value = query,
        onValueChange = onChange,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}

@Composable
fun FilterChips(
    filters: SearchFilters,
    onFilterChange: (SearchFilters) -> Unit,
    modifier: Modifier = Modifier
) {

    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)
    ) {

        item {
            PremiumFilterChip(
                text = "People",
                selected = filters.people
            ) {
                onFilterChange(filters.copy(people = !filters.people))
            }
        }

        item {
            PremiumFilterChip(
                text = "Groups",
                selected = filters.groups
            ) {
                onFilterChange(filters.copy(groups = !filters.groups))
            }
        }

        item {
            PremiumFilterChip(
                text = "Active",
                selected = filters.activeOnly
            ) {
                onFilterChange(filters.copy(activeOnly = !filters.activeOnly))
            }
        }
    }
}

@Composable
fun PremiumFilterChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    val bgColor =
        if (selected) AppColors.PrimaryPink
        else Color(0xFFF2F2F2)

    val textColor =
        if (selected) Color.White
        else Color(0xFF424242)

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .clickDebounce { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {

        AppText(
            text = text,
            fontSize = 13,
            color = textColor
        )
    }
}

@Composable
fun SearchResultItem(
    result: SearchResult,
    onClick: () -> Unit = {}
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.dp16, vertical = 6.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .clickDebounce { onClick() }
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(56.dp)
                .shadow(
                    elevation = 6.dp,
                    shape = CircleShape
                )
                .clip(CircleShape)
                .background(Color(0xFFEAEAEA)),
            contentAlignment = Alignment.Center
        ) {

            AppText(
                text = result.name.first().uppercase(),
                fontSize = 18,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                AppText(
                    text = result.name,
                    fontSize = 15,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.width(6.dp))

                if (result.type == "person") {

                    AppIcon(
                        icon = Icons.Default.Verified,
                        contentDescription = null,
                        tint = Color(0xFF1DA1F2),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(Modifier.height(2.dp))

            AppText(
                text = when (result.type.lowercase()) {
                    "group" -> "Community • 345 members"
                    "person" -> "Active member"
                    else -> result.type
                },
                fontSize = 12,
                color = Color(0xFF757575)
            )
        }

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(
                    AppColors.PrimaryPink.copy(alpha = 0.1f)
                )
                .border(
                    width = 1.dp,
                    color = AppColors.PrimaryPink.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(10.dp)
                )
                .clickDebounce { }
                .padding(horizontal = 14.dp, vertical = 7.dp),
            contentAlignment = Alignment.Center
        ) {

            AppText(
                text = if (result.type == "person") "Follow" else "Join",
                fontSize = 12,
                fontWeight = FontWeight.Bold
            )
        }
    }
}