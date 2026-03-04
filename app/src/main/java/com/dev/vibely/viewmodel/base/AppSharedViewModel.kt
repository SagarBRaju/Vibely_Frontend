package com.dev.vibely.viewmodel.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.vibely.networkutil.response.ProfileResponse
import com.dev.vibely.util.AppModule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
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

    private val _profileState = MutableStateFlow<ProfileResponse?>(null)
    val profileState = _profileState.asStateFlow()

    fun setProfile(profile: ProfileResponse) {
        _profileState.value = profile
    }
}