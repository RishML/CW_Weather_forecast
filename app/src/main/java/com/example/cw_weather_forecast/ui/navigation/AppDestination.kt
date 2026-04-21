package com.example.cw_weather_forecast.ui.navigation

sealed class AppDestination(val route: String) {
    data object CityList : AppDestination("city_list")
    data object Details : AppDestination("details/{cityName}/{latitude}/{longitude}") {

        fun createRoute(
            cityName: String,
            latitude: Double,
            longitude: Double
        ): String {
            return "details/$cityName/$latitude/$longitude"
        }
    }
}