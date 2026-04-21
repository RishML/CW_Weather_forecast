package com.example.cw_weather_forecast.ui.screens.citylist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cw_weather_forecast.BuildConfig
import com.example.cw_weather_forecast.data.remote.api.RetrofitFactory
import com.example.cw_weather_forecast.data.repository.CityRepository
import com.example.cw_weather_forecast.data.repository.WeatherRepository
import com.example.cw_weather_forecast.domain.model.CityWeather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CityListViewModel : ViewModel() {

    private val cityRepository = CityRepository(
        cityApi = RetrofitFactory.createCityApi(),
        apiKey = BuildConfig.API_NINJAS_KEY
    )

    private val weatherRepository = WeatherRepository(
        weatherApi = RetrofitFactory.createWeatherApi()
    )

    private val _cities = MutableStateFlow<List<CityWeather>>(emptyList())
    val cities: StateFlow<List<CityWeather>> = _cities

    fun addCity(cityName: String) {
        viewModelScope.launch {
            try {
            val city = cityRepository.findCityByName(cityName)

            if (city != null) {
                val forecast = weatherRepository.getForecast(
                    latitude = city.latitude,
                    longitude = city.longitude
                )

                if (forecast.isNotEmpty()) {
                    val cityWeather = CityWeather(
                        city = city,
                        temperature = forecast.first().temperature
                    )

                    _cities.value = _cities.value + cityWeather
                }
            }
            } catch (e: Exception) {

                e.printStackTrace()

            }
        }
    }
}