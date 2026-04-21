package com.example.cw_weather_forecast.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.cw_weather_forecast.data.local.entity.CityEntity

@Dao
interface CityDao {

    @Query("select * from cities")
    suspend fun getAllCities(): List<CityEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCity(city: CityEntity)

    @Query("delete from cities where name = :cityName")
    suspend fun deleteCityByName(cityName: String)
}