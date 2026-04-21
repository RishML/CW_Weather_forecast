package com.example.cw_weather_forecast.data.local

import android.content.Context
import androidx.room.Room

object DatabaseFactory {

    @Volatile
    private var database: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return database ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "weather_database"
            ).build()

            database = instance
            instance
        }
    }
}