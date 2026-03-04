package com.dev.vibely.viewmodel.splash

import androidx.lifecycle.viewModelScope
import com.dev.vibely.navigation.Routes
import com.dev.vibely.network.base.res.NetworkResult
import com.dev.vibely.networkutil.request.GetProfileRequest
import com.dev.vibely.networkutil.request.RefreshTokenRequest
import com.dev.vibely.util.AppModule
import com.dev.vibely.viewmodel.base.AppSharedViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel() : AppSharedViewModel() {

    private val sessionManager = AppModule.sessionManager
    private val repository = AppModule.authRepository

    private val _destination = MutableStateFlow<String?>(null)
    val destination = _destination.asStateFlow()

    init {
        handleStartup()
    }

    private fun handleStartup() {
        viewModelScope.launch {
            delay(3000)
            val isFirstLaunch = sessionManager.isFirstLaunch()
            val accessToken = sessionManager.getAccessToken()
            val refreshToken = sessionManager.getRefreshToken()
            val userId = sessionManager.getUserId()

            if (isFirstLaunch) {
                _destination.value = Routes.ONBOARDING
                sessionManager.setFirstLaunchCompleted()
                return@launch
            }

            if (accessToken.isNullOrBlank() ||
                refreshToken.isNullOrBlank() ||
                userId.isNullOrBlank()
            ) {
                _destination.value = Routes.LOGIN
                return@launch
            }

            when (
                val profileResult = repository.getProfile(
                    GetProfileRequest(userId = userId)

                )) {

                is NetworkResult.Success -> {
                    setProfile(profileResult.data!!)
                    _destination.value = Routes.PROFILE
                }

                is NetworkResult.Error -> {

                    if (profileResult.code == 401) {

                        val refreshResult = repository.refreshToken(
                            RefreshTokenRequest(
                                refreshToken = refreshToken
                            )
                        )

                        if (refreshResult is NetworkResult.Success) {

                            val newAccess =
                                refreshResult.data?.accessToken
                            val newRefresh =
                                refreshResult.data?.refreshToken
                            val newUserId =
                                refreshResult.data?.userId

                            if (!newAccess.isNullOrBlank() &&
                                !newRefresh.isNullOrBlank() &&
                                !newUserId.isNullOrBlank()
                            ) {

                                sessionManager.updateUserSession(
                                    accessToken = newAccess,
                                    refreshToken = newRefresh,
                                    userId = newUserId
                                )

                                _destination.value = Routes.PROFILE
                            } else {
                                sessionManager.clearSession()
                                _destination.value = Routes.LOGIN
                            }

                        } else {
                            sessionManager.clearSession()
                            _destination.value = Routes.LOGIN
                        }

                    } else {
                        sessionManager.clearSession()
                        _destination.value = Routes.LOGIN
                    }
                }

                else -> {
                    _destination.value = Routes.LOGIN
                }
            }
        }
    }
}