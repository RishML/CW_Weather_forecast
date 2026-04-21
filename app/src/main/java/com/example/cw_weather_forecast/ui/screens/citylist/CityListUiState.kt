package com.example.cw_weather_forecast.ui.screens.citylist

import com.example.cw_weather_forecast.domain.model.CityWeather

sealed interface CityListUiState {

    object Loading : CityListUiState

    data class Success(
        val cities: List<CityWeather>
    ) : CityListUiState

    data class Error(
        val message: String
    ) : CityListUiState

    object Empty : CityListUiState
}