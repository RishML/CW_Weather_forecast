package com.example.cw_weather_forecast.ui.screens.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cw_weather_forecast.data.repository.WeatherRepository

class DetailsViewModelFactory(
    private val weatherRepository: WeatherRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetailsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DetailsViewModel(weatherRepository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}