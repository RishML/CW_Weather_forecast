package com.example.cw_weather_forecast.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cw_weather_forecast.ui.screens.citylist.CityListScreen
import com.example.cw_weather_forecast.ui.screens.details.DetailsScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppDestination.CityList.route
    ) {
        composable(AppDestination.CityList.route) {
            CityListScreen(
                onOpenDetails = {
                    navController.navigate(AppDestination.Details.route)
                }
            )
        }

        composable(AppDestination.Details.route) {
            DetailsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}