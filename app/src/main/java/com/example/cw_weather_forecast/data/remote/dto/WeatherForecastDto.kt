package com.example.cw_weather_forecast.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherForecastDto(
    @SerialName("hourly")
    val hourly: HourlyDto
)