package com.dev.vibely.util

import android.app.Application
import com.dev.vibely.network.client.HttpClientProvider
import com.dev.vibely.networkutil.repo.AuthRepository
import com.dev.vibely.networkutil.service.AuthApiService

object AppModule {

    private lateinit var application: Application

    fun init(app: Application) {
        application = app
    }

    val sessionManager by lazy {
        SessionManager(application)
    }

    val deviceInfoProvider: DeviceInfoProvider by lazy {
        DeviceInfoProvider(application)
    }

    private val client = HttpClientProvider.client

    private val authApiService = AuthApiService(client)

    val authRepository = AuthRepository(authApiService)
}