package com.example.cw_weather_forecast.ui.screens.citylist

import com.example.cw_weather_forecast.domain.model.CityWeather

sealed interface CityListUiState {

    data object Loading : CityListUiState

    data class Success(
        val cities: List<CityWeather>
    ) : CityListUiState

    data class Error(
        val error: CityListError
    ) : CityListUiState

    data object Empty : CityListUiState
}