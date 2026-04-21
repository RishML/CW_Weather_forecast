package com.example.cw_weather_forecast.data.repository

import com.example.cw_weather_forecast.data.local.entity.CityEntity
import com.example.cw_weather_forecast.domain.model.City

fun CityEntity.toDomain(): City {
    return City(
        name = name,
        latitude = latitude,
        longitude = longitude
    )
}

fun City.toEntity(): CityEntity {
    return CityEntity(
        name = name,
        latitude = latitude,
        longitude = longitude
    )
}