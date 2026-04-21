package com.example.cw_weather_forecast.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.example.cw_weather_forecast.ui.navigation.AppNavHost

@Composable
fun App() {
    MaterialTheme {
        Surface {
            AppNavHost()
        }
    }
}