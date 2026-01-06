package com.mkiperszmid.ttvntest.home.data.remote

import com.mkiperszmid.ttvntest.home.data.remote.dto.WeatherCityResponse
import com.mkiperszmid.ttvntest.home.data.remote.dto.WeatherDetailResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class WeatherApi(
    private val httpClient: HttpClient,
) {

    private val geocodingUrl = "https://geocoding-api.open-meteo.com/v1/"
    private val detailUrl = "https://api.open-meteo.com/v1/"
    suspend fun getWeather(city: String): WeatherCityResponse {
        val response = httpClient.get("${geocodingUrl}search") {
            parameter("name", city)
        }

        return response.body<WeatherCityResponse>()
    }

    suspend fun getWeatherDetail(latitude: Double, longitude: Double): WeatherDetailResponse {
        val response = httpClient.get("${detailUrl}forecast") {
            parameter("latitude", latitude)
            parameter("longitude", longitude)
            parameter("current_weather", true)
        }
        return response.body<WeatherDetailResponse>()
    }
}