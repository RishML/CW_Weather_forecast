package com.example.cw_weather_forecast.ui.screens.citylist

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cw_weather_forecast.R
import com.example.cw_weather_forecast.WeatherApp
import com.example.cw_weather_forecast.data.local.LanguageManager

@Composable
fun CityListScreen(
    onOpenDetails: (String, Double, Double) -> Unit
) {
    var cityName by remember {
        mutableStateOf("")
    }

    val context = LocalContext.current
    val appContainer = (context.applicationContext as WeatherApp).appContainer

    val viewModel: CityListViewModel = viewModel(
        factory = CityListViewModelFactory(
            cityRepository = appContainer.cityRepository,
            weatherRepository = appContainer.weatherRepository
        )
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentLang = LanguageManager.getSavedLanguage(context)
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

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
                Text(stringResource(R.string.city_name))
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    if (cityName.isNotBlank()) {
                        viewModel.addCity(cityName.trim())
                        cityName = ""
                        keyboardController?.hide()
                        focusManager.clearFocus()
                    }
                },
                enabled = cityName.isNotBlank()
            ) {
                Text(stringResource(R.string.add_city))
            }

            Button(
                onClick = {
                    LanguageManager.toggleLanguage(context)
                    (context as? Activity)?.recreate()
                }
            ) {
                Text(
                    if (currentLang == "ru") {
                        "EN"
                    } else {
                        "RU"
                    }
                )
            }
        }

        when (uiState) {
            is CityListUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is CityListUiState.Empty -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Text(
                        text = stringResource(R.string.no_cities_yet),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            is CityListUiState.Error -> {
                val error = (uiState as CityListUiState.Error).error

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(stringResource(mapCityListErrorToText(error)))

                        Button(
                            onClick = {
                                viewModel.retry()
                            }
                        ) {
                            Text(stringResource(R.string.retry))
                        }
                    }
                }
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
                                    text = stringResource(
                                        R.string.temperature_celsius,
                                        cityWeather.temperature
                                    )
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
                                        Text(stringResource(R.string.details))
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            viewModel.deleteCity(cityWeather.city.name)
                                        }
                                    ) {
                                        Text(stringResource(R.string.delete))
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

private fun mapCityListErrorToText(error: CityListError): Int {
    return when (error) {
        CityListError.CITY_NOT_FOUND -> R.string.city_not_found
        CityListError.REQUEST_FAILED -> R.string.request_failed
        CityListError.WEATHER_LOAD_FAILED -> R.string.weather_load_failed
    }
}