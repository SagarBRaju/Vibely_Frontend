package com.dev.vibely.viewmodel.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.vibely.screens.search.SearchFilters
import com.dev.vibely.screens.search.SearchUiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SearchViewModel(
    private val repository: SearchRepository = SearchRepository()
) : ViewModel() {

    private val _state = MutableStateFlow(SearchUiState())
    val state = _state.asStateFlow()

    private var searchJob: Job? = null

    fun onQueryChange(query: String) {

        _state.update { it.copy(query = query) }

        if (query.length < 3) {
            _state.update { it.copy(results = emptyList()) }
            return
        }

        searchJob?.cancel()

        searchJob = viewModelScope.launch {

            delay(400)

            performSearch()
        }
    }

    fun updateFilters(filters: SearchFilters) {

        _state.update { it.copy(filters = filters) }

        if (_state.value.query.length >= 3) {
            performSearch()
        }
    }

    private fun performSearch() {

        viewModelScope.launch {

            _state.update { it.copy(isLoading = true) }

            val results = repository.search(
                query = _state.value.query,
                filters = _state.value.filters
            )

            _state.update {
                it.copy(
                    results = results,
                    isLoading = false
                )
            }
        }
    }
}