package com.mkiperszmid.ttvntest.home.presentation

import com.mkiperszmid.ttvntest.home.domain.model.WeatherInformation

data class HomeState(
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val weatherInformation: WeatherInformation? = null,
    val errorMessage: String? = null,
)