package com.mkiperszmid.ttvntest.home.data.mapper

import com.mkiperszmid.ttvntest.home.data.remote.dto.WeatherDetailResponse
import com.mkiperszmid.ttvntest.home.domain.model.WeatherInformation

fun WeatherDetailResponse.toDomain(cityName: String): WeatherInformation {
    return WeatherInformation(
        name = cityName,
        temperature = this.currentWeather.temperature,
        weatherCode = this.currentWeather.weathercode
    )
}