package com.example.cw_weather_forecast.ui.screens.citylist

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cw_weather_forecast.BuildConfig
import com.example.cw_weather_forecast.data.local.DatabaseFactory
import com.example.cw_weather_forecast.data.remote.api.RetrofitFactory
import com.example.cw_weather_forecast.data.repository.CityRepository
import com.example.cw_weather_forecast.data.repository.WeatherRepository
import com.example.cw_weather_forecast.domain.model.City
import com.example.cw_weather_forecast.domain.model.CityWeather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException

class CityListViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val cityDao = DatabaseFactory.getDatabase(application).cityDao()

    private val cityRepository = CityRepository(
        cityApi = RetrofitFactory.createCityApi(),
        cityDao = cityDao,
        apiKey = BuildConfig.API_NINJAS_KEY
    )

    private val weatherRepository = WeatherRepository(
        weatherApi = RetrofitFactory.createWeatherApi()
    )

    private val _cities = MutableStateFlow<List<CityWeather>>(emptyList())
    val cities: StateFlow<List<CityWeather>> = _cities

    init {
        loadSavedCities()
    }

    fun addCity(cityName: String) {
        viewModelScope.launch {
            try {
                val city = cityRepository.findCityByName(cityName)

                if (city != null) {
                    cityRepository.saveCity(city)
                    loadCitiesWithWeather()
                }
            } catch (e: HttpException) {
                Log.e("CityListViewModel", "Http error: ${e.code()}")
                Log.e("CityListViewModel", "Error body: ${e.response()?.errorBody()?.string()}")
            } catch (e: Exception) {
                Log.e("CityListViewModel", "Unexpected error", e)
            }
        }
    }

    fun deleteCity(cityName: String) {
        viewModelScope.launch {
            try {
                cityRepository.deleteCity(cityName)
                loadCitiesWithWeather()
            } catch (e: Exception) {
                Log.e("CityListViewModel", "Delete error", e)
            }
        }
    }

    private fun loadSavedCities() {
        viewModelScope.launch {
            try {
                loadCitiesWithWeather()
            } catch (e: Exception) {
                Log.e("CityListViewModel", "Load error", e)
            }
        }
    }

    private suspend fun loadCitiesWithWeather() {
        val savedCities = cityRepository.getSavedCities()
        val cityWeatherList = mutableListOf<CityWeather>()

        for (city in savedCities) {
            val forecast = weatherRepository.getForecast(
                latitude = city.latitude,
                longitude = city.longitude
            )

            if (forecast.isNotEmpty()) {
                cityWeatherList.add(
                    CityWeather(
                        city = city,
                        temperature = forecast.first().temperature
                    )
                )
            }
        }

        _cities.value = cityWeatherList
    }
}