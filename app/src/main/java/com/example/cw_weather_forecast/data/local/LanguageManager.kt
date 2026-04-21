package com.example.cw_weather_forecast.data.local

import android.content.Context
import android.content.ContextWrapper
import android.content.SharedPreferences
import android.content.res.Configuration
import java.util.Locale

object LanguageManager {

    private const val PREFS_NAME = "language_prefs"
    private const val KEY_LANGUAGE = "selected_language"

    fun saveLanguage(context: Context, languageTag: String) {
        getPreferences(context)
            .edit()
            .putString(KEY_LANGUAGE, languageTag)
            .apply()
    }

    fun getSavedLanguage(context: Context): String {
        return getPreferences(context).getString(KEY_LANGUAGE, "en") ?: "en"
    }

    fun wrapContext(context: Context): ContextWrapper {
        val languageTag = getSavedLanguage(context)
        val locale = Locale(languageTag)
        Locale.setDefault(locale)

        val configuration = Configuration(context.resources.configuration)
        configuration.setLocale(locale)

        val localizedContext = context.createConfigurationContext(configuration)
        return ContextWrapper(localizedContext)
    }

    private fun getPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun toggleLanguage(context: Context): String {
        val current = getSavedLanguage(context)
        val newLang = if (current == "ru") {
            "en"
        } else {
            "ru"
        }

        saveLanguage(context, newLang)
        return newLang
    }
}