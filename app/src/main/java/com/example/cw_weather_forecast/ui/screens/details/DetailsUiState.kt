package com.example.cw_weather_forecast.ui.screens.details

import com.example.cw_weather_forecast.domain.model.Weather

sealed interface DetailsUiState {

    object Loading : DetailsUiState

    data class Success(
        val forecast: List<Weather>
    ) : DetailsUiState

    data class Error(
        val message: String
    ) : DetailsUiState

    object Empty : DetailsUiState
}