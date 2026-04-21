package com.example.cw_weather_forecast.data.repository

import com.example.cw_weather_forecast.domain.model.Weather
import java.util.Calendar

fun List<Weather>.findNearestToNow(): Weather? {
    if (isEmpty()) {
        return null
    }

    val currentHour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)

    val sameDayOrNextHour = firstOrNull { weather ->
        val hour = weather.time
            .substringAfter("T")
            .substringBefore(":")
            .toIntOrNull() ?: return@firstOrNull false

        hour >= currentHour
    }

    return sameDayOrNextHour ?: lastOrNull()
}