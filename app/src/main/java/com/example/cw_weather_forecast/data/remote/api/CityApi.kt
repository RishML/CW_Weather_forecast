package com.example.cw_weather_forecast.data.remote.api

import com.example.cw_weather_forecast.data.remote.dto.CityDto
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface CityApi {

    @GET("v1/city")
    suspend fun getCitiesByName(
        @Header("X-Api-Key") apiKey: String,
        @Query("name") cityName: String,
        @Query("limit") limit: Int = 1
    ): List<CityDto>
}