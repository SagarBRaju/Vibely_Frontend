package com.dev.vibely.viewmodel.search

import com.dev.vibely.screens.search.SearchFilters
import com.dev.vibely.screens.search.SearchResult
import kotlinx.coroutines.delay

class SearchRepository {

    suspend fun search(
        query: String,
        filters: SearchFilters
    ): List<SearchResult> {

        delay(1000)

        val dummy = listOf(
            SearchResult("1", "Alex Johnson", "person", true),
            SearchResult("2", "AI Builders", "group", true),
            SearchResult("3", "Startup Founders", "group", false),
            SearchResult("4", "John Carter", "person", true),
            SearchResult("5", "Fitness Tribe", "group", true),
            SearchResult("6", "Alex Johnson", "person", true),
            SearchResult("7", "Alex Johnson", "person", true),
            SearchResult("8", "Alex Johnson", "person", true),
            SearchResult("9", "Alex Johnson", "person", true),
            SearchResult("10", "Fitness Tribe", "group", true),
            SearchResult("11", "Alex Johnson", "person", true),
            SearchResult("12", "Alex Johnson", "person", true),
            SearchResult("13", "Alex Johnson", "person", true),
            SearchResult("14", "Alex Johnson", "person", true),
        )

        return dummy.filter {

            val matchesQuery =
                it.name.contains(query, true)

            val matchesType =
                when {
                    filters.people && it.type != "person" -> false
                    filters.groups && it.type != "group" -> false
                    else -> true
                }

            val matchesActive =
                if (filters.activeOnly) it.active else true

            matchesQuery && matchesType && matchesActive
        }
    }
}