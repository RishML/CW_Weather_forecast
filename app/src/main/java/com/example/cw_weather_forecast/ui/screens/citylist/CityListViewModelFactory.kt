package com.example.cw_weather_forecast.ui.screens.citylist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cw_weather_forecast.data.repository.CityRepository
import com.example.cw_weather_forecast.data.repository.WeatherRepository

class CityListViewModelFactory(
    private val cityRepository: CityRepository,
    private val weatherRepository: WeatherRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CityListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CityListViewModel(
                cityRepository = cityRepository,
                weatherRepository = weatherRepository
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}