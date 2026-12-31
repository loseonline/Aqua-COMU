package com.example

import android.app.Application
import com.example.data.AquaTankRepository
import com.example.data.local.AquaTankDatabase
import com.example.data.local.AquaTankPreferences

class AppContainer(application: Application) {
    val database: AquaTankDatabase by lazy { AquaTankDatabase.getInstance(application) }
    val preferences: AquaTankPreferences by lazy { AquaTankPreferences(application) }
    val repository: AquaTankRepository by lazy { AquaTankRepository(database, preferences) }
}

class AquaTankApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
