package com.mkiperszmid.ttvntest.home.di

import com.mkiperszmid.ttvntest.home.data.HomeRepositoryImpl
import com.mkiperszmid.ttvntest.home.data.remote.WeatherApi
import com.mkiperszmid.ttvntest.home.domain.HomeRepository
import com.mkiperszmid.ttvntest.home.presentation.HomeViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import kotlin.time.Duration.Companion.minutes

val homeModule = module {
    singleOf(::HomeRepositoryImpl).bind(HomeRepository::class)
    single<HttpClient> {
        HttpClient(Android) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
            install(Logging) {
                logger = Logger.SIMPLE
                level = LogLevel.ALL
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 10.minutes.inWholeMilliseconds
                connectTimeoutMillis = 10.minutes.inWholeMilliseconds
                socketTimeoutMillis = 10.minutes.inWholeMilliseconds
            }
        }
    }
    viewModelOf(::HomeViewModel)
    singleOf(::WeatherApi)

}