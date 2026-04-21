package com.example.cw_weather_forecast.ui.screens.citylist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme

@Composable
fun CityListScreen(
    onOpenDetails: (String, Double, Double) -> Unit,
    viewModel: CityListViewModel = viewModel()
) {
    var cityName by remember {
        mutableStateOf("")
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = cityName,
            onValueChange = { cityName = it },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("City name")
            }
        )

        Button(
            onClick = {
                if (cityName.isNotBlank()) {
                    viewModel.addCity(cityName.trim())
                    cityName = ""
                }
            }
        ) {
            Text("Add city")
        }

        when (uiState) {

            is CityListUiState.Loading -> {
                Text("Loading...")
            }

            is CityListUiState.Empty -> {
                Text("No cities yet")
            }

            is CityListUiState.Error -> {
                val message = (uiState as CityListUiState.Error).message
                Text("Error: $message")
            }

            is CityListUiState.Success -> {
                val cities = (uiState as CityListUiState.Success).cities

                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cities) { cityWeather ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = cityWeather.city.name,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = "${cityWeather.temperature}°C",
                                    style = MaterialTheme.typography.bodyLarge
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = {
                                            onOpenDetails(
                                                cityWeather.city.name,
                                                cityWeather.city.latitude,
                                                cityWeather.city.longitude
                                            )
                                        }
                                    ) {
                                        Text("Details")
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.deleteCity(cityWeather.city.name)
                                        }
                                    ) {
                                        Text("Delete")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}