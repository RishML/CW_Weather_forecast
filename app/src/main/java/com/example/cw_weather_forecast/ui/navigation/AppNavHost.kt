package com.example.cw_weather_forecast.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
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
                onOpenDetails = { cityName, latitude, longitude ->
                    navController.navigate(
                        AppDestination.Details.createRoute(
                            cityName = cityName,
                            latitude = latitude,
                            longitude = longitude
                        )
                    )
                }
            )
        }

        composable(
            route = AppDestination.Details.route,
            arguments = listOf(
                navArgument("cityName") {
                    type = NavType.StringType
                },
                navArgument("latitude") {
                    type = NavType.StringType
                },
                navArgument("longitude") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val cityName = backStackEntry.arguments?.getString("cityName").orEmpty()
            val latitude = backStackEntry.arguments?.getString("latitude")?.toDoubleOrNull() ?: 0.0
            val longitude = backStackEntry.arguments?.getString("longitude")?.toDoubleOrNull() ?: 0.0

            DetailsScreen(
                cityName = cityName,
                latitude = latitude,
                longitude = longitude,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}