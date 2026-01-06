package com.mkiperszmid.ttvntest.home.presentation

sealed interface HomeEvent {
    data class OnSearchQueryChanged(val query: String) : HomeEvent
}