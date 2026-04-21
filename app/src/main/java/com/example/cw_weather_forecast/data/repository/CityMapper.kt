package com.example.cw_weather_forecast.data.repository

import com.example.cw_weather_forecast.data.remote.dto.CityDto
import com.example.cw_weather_forecast.domain.model.City

fun CityDto.toDomain(): City {
    return City(
        name = name,
        latitude = latitude,
        longitude = longitude
    )
}