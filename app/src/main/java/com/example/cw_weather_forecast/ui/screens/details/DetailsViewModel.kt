package com.example.cw_weather_forecast.ui.screens.details

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cw_weather_forecast.data.remote.api.RetrofitFactory
import com.example.cw_weather_forecast.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailsViewModel : ViewModel() {

    private val weatherRepository = WeatherRepository(
        weatherApi = RetrofitFactory.createWeatherApi()
    )

    private val _uiState = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val uiState: StateFlow<DetailsUiState> = _uiState

    fun loadForecast(
        latitude: Double,
        longitude: Double
    ) {
        viewModelScope.launch {
            _uiState.value = DetailsUiState.Loading

            try {
                val forecast = weatherRepository.getForecast(
                    latitude = latitude,
                    longitude = longitude
                )

                if (forecast.isEmpty()) {
                    _uiState.value = DetailsUiState.Empty
                } else {
                    _uiState.value = DetailsUiState.Success(forecast)
                }
            } catch (e: Exception) {
                Log.e("DetailsViewModel", "Failed to load forecast", e)
                _uiState.value = DetailsUiState.Error(DetailsError.WEATHER_LOAD_FAILED)
            }
        }
    }

    fun retry(
        latitude: Double,
        longitude: Double
    ) {
        loadForecast(latitude, longitude)
    }
}