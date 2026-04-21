package com.example.cw_weather_forecast.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun LanguageSwitcher(
    onSelectRussian: () -> Unit,
    onSelectEnglish: () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onSelectRussian) {
            Text("RU")
        }

        Button(onClick = onSelectEnglish) {
            Text("EN")
        }
    }
}