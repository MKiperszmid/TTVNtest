package com.mkiperszmid.ttvntest.home.data

import com.mkiperszmid.ttvntest.home.data.mapper.toDomain
import com.mkiperszmid.ttvntest.home.data.remote.WeatherApi
import com.mkiperszmid.ttvntest.home.domain.HomeRepository
import com.mkiperszmid.ttvntest.home.domain.model.WeatherInformation
import kotlinx.coroutines.CancellationException

class HomeRepositoryImpl(
    private val api: WeatherApi
) : HomeRepository {
    override suspend fun getWeather(city: String): Result<WeatherInformation> {
        return try {
            val response = api.getWeather(city).results.first()
            val latitude = response.latitude
            val longitude = response.longitude
            val detailResponse = api.getWeatherDetail(latitude, longitude)
            Result.success(detailResponse.toDomain(city))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}