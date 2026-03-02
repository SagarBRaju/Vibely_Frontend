package com.dev.vibely.viewmodel.auth.login

import androidx.lifecycle.viewModelScope
import com.dev.vibely.network.base.res.NetworkResult
import com.dev.vibely.networkutil.repo.AuthRepository
import com.dev.vibely.networkutil.request.LoginEmailAndPasswordRequest
import com.dev.vibely.networkutil.response.TokenResponse
import com.dev.vibely.screens.auth.login.LoginType
import com.dev.vibely.util.AppModule
import com.dev.vibely.viewmodel.base.AppSharedViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LoginViewModel : AppSharedViewModel() {

    private val authRepository: AuthRepository = AppModule.authRepository

    private val emailRegex =
        Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")

    private val passwordRegex =
        Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$")

    private val mobileRegex =
        Regex("^[6-9]\\d{9}$")

    private val otpRegex =
        Regex("^\\d{6}$")

    private val _loginType =
        MutableStateFlow(LoginType.EMAIL_PASSWORD)

    val loginType = _loginType.asStateFlow()

    fun setLoginType(type: LoginType) {
        _loginType.value = type
        resetOtpState()
    }

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    private val _emailError = MutableStateFlow<String?>(null)
    val emailError = _emailError.asStateFlow()

    private val _passwordError = MutableStateFlow<String?>(null)
    val passwordError = _passwordError.asStateFlow()

    private val _mobile = MutableStateFlow("")
    val mobile = _mobile.asStateFlow()

    private val _otp = MutableStateFlow("")
    val otp = _otp.asStateFlow()

    private val _otpLoading = MutableStateFlow(false)
    val otpLoading = _otpLoading.asStateFlow()

    private val _otpSent =
        MutableStateFlow(false)

    val otpSent = _otpSent.asStateFlow()

    private val _resendTimer =
        MutableStateFlow(0)

    val resendTimer = _resendTimer.asStateFlow()

    private val isEmailValid =
        email.map {
            emailRegex.matches(it)
        }.stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            false
        )

    private val isPasswordValid =
        password.map {
            passwordRegex.matches(it)
        }.stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            false
        )

    private val isMobileValid =
        mobile.map {
            mobileRegex.matches(it)
        }.stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            false
        )

    private val isOtpValid =
        otp.map {
            otpRegex.matches(it)
        }.stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            false
        )

    val isPasswordLoginEnabled =
        combine(
            isEmailValid,
            isPasswordValid,
        ) { emailValid, passValid ->

            emailValid &&
                    passValid
        }.stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            false
        )

    val isSendOtpEnabled =
        combine(
            loginType,
            isEmailValid,
            isMobileValid,
            otpLoading
        ) { type, emailValid, mobileValid, loading ->

            when (type) {

                LoginType.EMAIL_OTP ->
                    emailValid && !loading

                LoginType.MOBILE_OTP ->
                    mobileValid && !loading

                else -> false
            }
        }.stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            false
        )


    val isVerifyOtpEnabled = isOtpValid
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            false
        )


    fun updateEmail(value: String) {
        _emailError.value =
            when {
                value.isEmpty() ->
                    "Email required"

                !emailRegex.matches(value) ->
                    "Invalid email format"

                else -> null
            }
        _email.value = value
    }

    fun updatePassword(value: String) {
        _passwordError.value =
            when {
                value.isEmpty() ->
                    "Password required"

                !passwordRegex.matches(value) ->
                    "Password must contain:\n" +
                            "• 8 characters\n" +
                            "• Uppercase\n" +
                            "• Lowercase\n" +
                            "• Number\n" +
                            "• Special character"

                else -> null
            }
        _password.value = value
    }

    fun updateMobile(value: String) {

        if (value.length <= 10)
            _mobile.value = value
    }

    fun updateOtp(value: String) {

        if (value.length <= 6)
            _otp.value = value
    }


    private val _loginWithEmailAndPasswordState =
        MutableStateFlow<NetworkResult<TokenResponse>?>(null)

    val loginWithEmailAndPasswordState =
        _loginWithEmailAndPasswordState.asStateFlow()

    fun loginWithEmailAndPassword() {
        viewModelScope.launch {
            _loginWithEmailAndPasswordState.value =
                NetworkResult.Loading
            val response =
                authRepository.loginWithEmailAndPassword(
                    LoginEmailAndPasswordRequest(
                        email = email.value,
                        password = password.value,
                    )
                )
            _loginWithEmailAndPasswordState.value = response

            if (response is NetworkResult.Success) {
                val accessToken = response.data?.accessToken
                val refreshToken = response.data?.refreshToken
                val userId = response.data?.userId
                if (accessToken != null && userId != null && refreshToken != null)
                    saveUserSession(
                        accessToken = accessToken,
                        userId = userId,
                        refreshToken = refreshToken
                    )
            }
        }
    }

    fun sendOtp() {
        viewModelScope.launch {
            _otpLoading.value = true
            delay(1500)
            _otpLoading.value = false
            _otpSent.value = true
            startResendTimer()
        }
    }

    fun resendOtp() {
        if (_resendTimer.value > 0)
            return
        sendOtp()
    }

    private fun startResendTimer() {
        viewModelScope.launch {
            _resendTimer.value = 30
            while (_resendTimer.value > 0) {
                delay(1000)
                _resendTimer.value--
            }
        }
    }

    private fun resetOtpState() {
        _otpSent.value = false
        _otp.value = ""
        _resendTimer.value = 0
    }
}