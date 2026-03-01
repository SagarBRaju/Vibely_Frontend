package com.dev.vibely.viewmodel.auth

import androidx.lifecycle.viewModelScope
import com.dev.vibely.network.base.res.NetworkResult
import com.dev.vibely.networkutil.request.VerifyEmailRequest
import com.dev.vibely.networkutil.response.EmailVerificationResponse
import com.dev.vibely.networkutil.response.TokenResponse
import com.dev.vibely.util.AppModule
import com.dev.vibely.util.AppModule.deviceInfoProvider
import com.dev.vibely.viewmodel.AppSharedViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class VerifyEmailViewModel() : AppSharedViewModel() {

    private val authRepository = AppModule.authRepository

    private val _otp = MutableStateFlow("")
    val otp = _otp.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _resendLoading = MutableStateFlow(false)
    val resendLoading = _resendLoading.asStateFlow()

    fun updateOtp(value: String) {
        if (value.length <= 6)
            _otp.value = value

        if (_verifyEmailState.value is NetworkResult.Error) {
            _verifyEmailState.value = NetworkResult.Idle
        }
    }

    private val _verifyEmailState =
        MutableStateFlow<NetworkResult<EmailVerificationResponse>?>(NetworkResult.Idle)

    val verifyEmailState =
        _verifyEmailState.asStateFlow()

    fun verifyEmail(otpId: String, email: String) {
        viewModelScope.launch {
            _verifyEmailState.value =
                NetworkResult.Loading
            val response =
                authRepository.verifyEmail(
                    VerifyEmailRequest(
                        email = email,
                        otpId = otpId,
                        otp = otp.value,
                    )
                )
            _verifyEmailState.value = response
        }
    }

    fun resendCode() {
        viewModelScope.launch {
            _resendLoading.value = true
            delay(1500)
            _resendLoading.value = false
        }
    }
}