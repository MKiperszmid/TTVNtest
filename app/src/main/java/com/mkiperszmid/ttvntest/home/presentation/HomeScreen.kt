package com.mkiperszmid.ttvntest.home.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mkiperszmid.ttvntest.home.domain.model.WeatherInformation
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    viewmodel: HomeViewModel = koinViewModel()
) {
    val state = viewmodel.state

    Scaffold(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(it)) {
            TextField(
                value = state.searchQuery,
                onValueChange = { viewmodel.onEvent(HomeEvent.OnSearchQueryChanged(it)) })
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .fillMaxSize()
                        .wrapContentSize()
                )
            } else {
                state.weatherInformation?.let {
                    WeatherInfo(it, modifier = Modifier.fillMaxSize())
                }
                state.errorMessage?.let {
                    Error(it, modifier = Modifier.fillMaxSize())
                }
                if (state.weatherInformation == null && state.errorMessage == null) {
                    Empty(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }

}

@Composable
fun Error(error: String,modifier: Modifier = Modifier) {
    Text("Oops, we encountered an error: $error", modifier = modifier)
}

@Composable
fun Empty(modifier: Modifier = Modifier) {
    Text("Make your search!", modifier = modifier)
}

@Composable
fun WeatherInfo(weatherInformation: WeatherInformation, modifier: Modifier) {
    Column(modifier = modifier) {
        Text(weatherInformation.name)
        Text(weatherInformation.temperature.toString())
        Text(weatherInformation.weatherCode.toString())
    }
}
