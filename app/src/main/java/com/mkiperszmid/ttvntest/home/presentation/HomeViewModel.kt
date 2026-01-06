package com.mkiperszmid.ttvntest.home.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mkiperszmid.ttvntest.home.domain.HomeRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class HomeViewModel(
    private val repository: HomeRepository
) : ViewModel() {
    var state by mutableStateOf(HomeState())
        private set

    val searchQueryFlow = MutableStateFlow("")

    var searchJob: Job? = null

    init {
        viewModelScope.launch {
            searchQueryFlow.debounce(500L).collectLatest {
                getWeather()
            }
        }
    }

    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnSearchQueryChanged -> {
                state = state.copy(
                    searchQuery = event.query
                )

                viewModelScope.launch {
                    searchQueryFlow.emit(event.query)
                }

            }
        }
    }

    private fun getWeather() {
        if (state.searchQuery.isBlank()) return
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            state = state.copy(isLoading = true, weatherInformation = null)
            repository.getWeather(state.searchQuery).onSuccess {
                state = state.copy(
                    weatherInformation = it
                )
            }.onFailure {
                state = state.copy(errorMessage = it.message ?: "Unknown error")
            }
            state = state.copy(isLoading = false)
        }
    }
}