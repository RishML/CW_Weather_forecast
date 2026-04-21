package com.example.cw_weather_forecast

import android.app.Application
import com.example.cw_weather_forecast.data.AppContainer

class WeatherApp : Application() {

    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
    }
}