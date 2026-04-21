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
import com.example.cw_weather_forecast.data.repository.findNearestToNow
import com.example.cw_weather_forecast.domain.model.CityWeather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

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

    private val _uiState = MutableStateFlow<CityListUiState>(CityListUiState.Loading)
    val uiState: StateFlow<CityListUiState> = _uiState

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
                } else {
                    _uiState.value = CityListUiState.Error(CityListError.CITY_NOT_FOUND)
                }
            } catch (e: Exception) {
                _uiState.value = CityListUiState.Error(CityListError.REQUEST_FAILED)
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

    fun retry() {
        loadSavedCities()
    }

    private suspend fun loadCitiesWithWeather() {
        _uiState.value = CityListUiState.Loading

        try {
            val savedCities = cityRepository.getSavedCities()

            if (savedCities.isEmpty()) {
                _uiState.value = CityListUiState.Empty
                return
            }

            val result = mutableListOf<CityWeather>()

            for (city in savedCities) {
                val forecast = weatherRepository.getForecast(
                    latitude = city.latitude,
                    longitude = city.longitude
                )

                val currentWeather = forecast.findNearestToNow()

                if (currentWeather != null) {
                    result.add(
                        CityWeather(
                            city = city,
                            temperature = currentWeather.temperature
                        )
                    )
                }
            }

            _uiState.value = CityListUiState.Success(result)
        } catch (e: Exception) {
            _uiState.value = CityListUiState.Error(CityListError.WEATHER_LOAD_FAILED)
        }
    }
}