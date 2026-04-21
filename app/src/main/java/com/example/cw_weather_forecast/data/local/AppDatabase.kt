package com.example.cw_weather_forecast.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.cw_weather_forecast.data.local.dao.CityDao
import com.example.cw_weather_forecast.data.local.entity.CityEntity

@Database(
    entities = [CityEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun cityDao(): CityDao
}