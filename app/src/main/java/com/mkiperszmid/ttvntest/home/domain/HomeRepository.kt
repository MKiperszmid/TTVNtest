package com.mkiperszmid.ttvntest.home.domain

import com.mkiperszmid.ttvntest.home.domain.model.WeatherInformation

interface HomeRepository {
    suspend fun getWeather(city: String): Result<WeatherInformation>
}