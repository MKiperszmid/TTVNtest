package com.mkiperszmid.ttvntest.home.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherCityResponse(
    @SerialName("generationtime_ms")
    val generationtimeMs: Double,
    @SerialName("results")
    val results: List<Result>
)