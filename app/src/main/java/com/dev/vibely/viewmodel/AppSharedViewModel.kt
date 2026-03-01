package com.dev.vibely.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.vibely.util.AppModule
import kotlinx.coroutines.launch

open class AppSharedViewModel : ViewModel() {

    private val sessionManager = AppModule.sessionManager

    protected fun saveUserSession(
        accessToken: String,
        refreshToken: String,
        userId: String
    ) {
        println( "token"+accessToken)
        viewModelScope.launch {
            sessionManager.saveUserSession(accessToken, refreshToken, userId)
        }
    }
}