package com.example.cw_weather_forecast.ui.screens.details

fun formatWeatherTime(value: String): String {
    return value.substringAfter("T")
}