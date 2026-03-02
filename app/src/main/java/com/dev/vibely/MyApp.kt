package com.dev.vibely

import android.app.Application
import com.dev.vibely.util.AppModule

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppModule.init(this)
    }
}