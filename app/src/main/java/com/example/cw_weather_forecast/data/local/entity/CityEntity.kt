package com.example.cw_weather_forecast.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cities")
data class CityEntity(
    @PrimaryKey
    val name: String,
    val latitude: Double,
    val longitude: Double
)