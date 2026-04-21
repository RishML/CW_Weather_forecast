package com.example.cw_weather_forecast.data.repository

import com.example.cw_weather_forecast.data.remote.dto.WeatherForecastDto
import com.example.cw_weather_forecast.domain.model.Weather

fun WeatherForecastDto.toDomainList(): List<Weather> {
    val result = mutableListOf<Weather>()

    val times = hourly.time
    val temperatures = hourly.temperature2m
    val size = minOf(times.size, temperatures.size)

    for (index in 0 until size) {
        result.add(
            Weather(
                time = times[index],
                temperature = temperatures[index]
            )
        )
    }

    return result
}