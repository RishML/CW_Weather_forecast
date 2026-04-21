package com.example.cw_weather_forecast.data.repository

import com.example.cw_weather_forecast.data.remote.api.CityApi
import com.example.cw_weather_forecast.domain.model.City

class CityRepository(
    private val cityApi: CityApi,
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

        return cities.first().toDomain()
    }
}