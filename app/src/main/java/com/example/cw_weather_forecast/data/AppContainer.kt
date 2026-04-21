package com.example.cw_weather_forecast.data

import android.content.Context
import com.example.cw_weather_forecast.BuildConfig
import com.example.cw_weather_forecast.data.local.DatabaseFactory
import com.example.cw_weather_forecast.data.remote.api.RetrofitFactory
import com.example.cw_weather_forecast.data.repository.CityRepository
import com.example.cw_weather_forecast.data.repository.WeatherRepository

class AppContainer(
    context: Context
) {
    private val database = DatabaseFactory.getDatabase(context)

    private val cityApi = RetrofitFactory.createCityApi()
    private val weatherApi = RetrofitFactory.createWeatherApi()

    val cityRepository = CityRepository(
        cityApi = cityApi,
        cityDao = database.cityDao(),
        apiKey = BuildConfig.API_NINJAS_KEY
    )

    val weatherRepository = WeatherRepository(
        weatherApi = weatherApi
    )
}