package com.dev.vibely.screens.search

data class SearchFilters(
    val people: Boolean = false,
    val groups: Boolean = false,
    val activeOnly: Boolean = false
)

data class SearchResult(
    val id: String,
    val name: String,
    val type: String,
    val active: Boolean
)

data class SearchUiState(
    val query: String = "",
    val filters: SearchFilters = SearchFilters(),
    val results: List<SearchResult> = emptyList(),
    val isLoading: Boolean = false
)