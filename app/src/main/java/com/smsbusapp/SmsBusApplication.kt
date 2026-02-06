package com.smsbusapp

import android.app.Application
import com.smsbusapp.data.AppContainer

class SmsBusApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
