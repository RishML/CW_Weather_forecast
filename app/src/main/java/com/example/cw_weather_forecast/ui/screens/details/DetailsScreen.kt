package com.example.cw_weather_forecast.ui.screens.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cw_weather_forecast.R
import android.app.Application
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cw_weather_forecast.WeatherApp

@Composable
fun DetailsScreen(
    cityName: String,
    latitude: Double,
    longitude: Double,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val appContainer = (context.applicationContext as WeatherApp).appContainer

    val viewModel: DetailsViewModel = viewModel(
        factory = DetailsViewModelFactory(appContainer.weatherRepository)
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(latitude, longitude) {
        viewModel.loadForecast(latitude, longitude)
    }

    when (uiState) {
        is DetailsUiState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is DetailsUiState.Empty -> {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Text(
                    text = stringResource(R.string.no_forecast_data),
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        is DetailsUiState.Error -> {
            val error = (uiState as DetailsUiState.Error).error

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(mapDetailsErrorToText(error)))

                    Button(
                        onClick = {
                            viewModel.retry(latitude, longitude)
                        }
                    ) {
                        Text(stringResource(R.string.retry))
                    }
                }
            }
        }

        is DetailsUiState.Success -> {
            val forecast = (uiState as DetailsUiState.Success).forecast

            val firstDateTime = forecast.firstOrNull()?.time.orEmpty()
            val firstDate = formatWeatherDate(firstDateTime)

            val dayForecast = forecast.filter { weather ->
                formatWeatherDate(weather.time) == firstDate
            }

            LazyColumn(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = cityName,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Button(onClick = onBack) {
                            Text(stringResource(R.string.back))
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        androidx.compose.foundation.layout.Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.hourly_forecast),
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = stringResource(R.string.forecast_date, firstDate),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                items(dayForecast) { weather ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(formatWeatherTime(weather.time))

                            Text(
                                text = stringResource(
                                    R.string.temperature_celsius,
                                    weather.temperature
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun mapDetailsErrorToText(error: DetailsError): Int {
    return when (error) {
        DetailsError.WEATHER_LOAD_FAILED -> R.string.forecast_load_failed
    }
}