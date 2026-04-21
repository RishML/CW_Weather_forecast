package com.example.cw_weather_forecast.data.repository

import com.example.cw_weather_forecast.data.local.dao.CityDao
import com.example.cw_weather_forecast.data.remote.api.CityApi
import com.example.cw_weather_forecast.domain.model.City
import java.util.Locale

class CityRepository(
    private val cityApi: CityApi,
    private val cityDao: CityDao,
    private val apiKey: String
) {

    suspend fun findCityByName(cityName: String): City? {
        val cities = cityApi.getCitiesByName(
            apiKey = apiKey,
            cityName = cityName
        )

        if (cities.isEmpty()) {
            return null
        }

        val normalizedInput = cityName.trim().lowercase(Locale.getDefault())

        val exactMatch = cities.firstOrNull { cityDto ->
            cityDto.name.trim().lowercase(Locale.getDefault()) == normalizedInput
        }

        return exactMatch?.toDomain()
    }

    suspend fun getSavedCities(): List<City> {
        return cityDao.getAllCities().map { it.toDomain() }
    }

    suspend fun saveCity(city: City) {
        cityDao.insertCity(city.toEntity())
    }

    suspend fun deleteCity(cityName: String) {
        cityDao.deleteCityByName(cityName)
    }
}