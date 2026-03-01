package com.dev.vibely.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.vibely.util.AppModule
import kotlinx.coroutines.launch

open class AppSharedViewModel : ViewModel() {

    private val sessionManager = AppModule.sessionManager

    protected fun saveUserSession(
        token: String,
        userId: String
    ) {
        viewModelScope.launch {
            sessionManager.saveUserSession(token, "", userId)
        }
    }
}