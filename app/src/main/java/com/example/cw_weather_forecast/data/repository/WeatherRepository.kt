package com.example.cw_weather_forecast.data.repository

import com.example.cw_weather_forecast.data.remote.api.WeatherApi
import com.example.cw_weather_forecast.domain.model.Weather

class WeatherRepository(
    private val weatherApi: WeatherApi
) {

    suspend fun getForecast(
        latitude: Double,
        longitude: Double
    ): List<Weather> {
        return weatherApi.getForecast(
            latitude = latitude,
            longitude = longitude
        ).toDomainList()
    }
}