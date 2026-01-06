package com.mkiperszmid.ttvntest.home.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mkiperszmid.ttvntest.home.domain.HomeRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class HomeViewModel(
    private val repository: HomeRepository
) : ViewModel() {
    var state by mutableStateOf(HomeState())
        private set

    val searchQueryFlow = MutableStateFlow("")

    init {
        viewModelScope.launch {
            searchQueryFlow.debounce(500L).distinctUntilChanged().collectLatest {
                getWeather(it)
            }
        }
    }

    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnSearchQueryChanged -> {
                state = state.copy(
                    searchQuery = event.query
                )

                searchQueryFlow.value = event.query

            }
        }
    }

    private suspend fun getWeather(city: String) {
        if (city.isBlank()) return
        state = state.copy(isLoading = true, weatherInformation = null, errorMessage = null)
        repository.getWeather(city).onSuccess {
            state = state.copy(
                weatherInformation = it
            )
        }.onFailure {
            state = state.copy(errorMessage = it.message ?: "Unknown error")
        }
        state = state.copy(isLoading = false)
    }
}
