package com.dev.vibely.viewmodel.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.dev.vibely.viewmodel.enums.ResetStep

class ForgotPasswordViewModel : ViewModel() {

    // =========================
    // Regex
    // =========================

    private val emailRegex =
        Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")

    private val passwordRegex =
        Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,}$")

    private val otpRegex =
        Regex("^\\d{6}$")


    // =========================
    // State
    // =========================

    private val _step =
        MutableStateFlow(ResetStep.EMAIL)

    val step = _step.asStateFlow()


    private val _email =
        MutableStateFlow("")

    val email = _email.asStateFlow()


    private val _otp =
        MutableStateFlow("")

    val otp = _otp.asStateFlow()


    private val _password =
        MutableStateFlow("")

    val password = _password.asStateFlow()


    private val _confirmPassword =
        MutableStateFlow("")

    val confirmPassword = _confirmPassword.asStateFlow()


    private val _loading =
        MutableStateFlow(false)

    val loading = _loading.asStateFlow()


    private val _timer =
        MutableStateFlow(0)

    val timer = _timer.asStateFlow()


    // =========================
    // Validation
    // =========================

    val isEmailValid =
        email.map { emailRegex.matches(it) }
            .stateIn(viewModelScope,
                SharingStarted.Eagerly, false)


    val isOtpValid =
        otp.map { otpRegex.matches(it) }
            .stateIn(viewModelScope,
                SharingStarted.Eagerly, false)


    val isPasswordValid =
        password.map { passwordRegex.matches(it) }
            .stateIn(viewModelScope,
                SharingStarted.Eagerly, false)


    val isConfirmPasswordValid =
        combine(password, confirmPassword) { p, c ->
            p == c && p.isNotEmpty()
        }.stateIn(viewModelScope,
            SharingStarted.Eagerly, false)


    val isSendOtpEnabled =
        combine(isEmailValid, loading) { valid, loading ->
            valid && !loading
        }.stateIn(viewModelScope,
            SharingStarted.Eagerly, false)


    val isVerifyOtpEnabled =
        combine(isOtpValid, loading) { valid, loading ->
            valid && !loading
        }.stateIn(viewModelScope,
            SharingStarted.Eagerly, false)


    val isUpdatePasswordEnabled =
        combine(
            isPasswordValid,
            isConfirmPasswordValid,
            loading
        ) { pass, confirm, loading ->

            pass && confirm && !loading

        }.stateIn(viewModelScope,
            SharingStarted.Eagerly, false)


    // =========================
    // Update functions
    // =========================

    fun updateEmail(v: String) {
        _email.value = v
    }

    fun updateOtp(v: String) {
        if (v.length <= 6)
            _otp.value = v
    }

    fun updatePassword(v: String) {
        _password.value = v
    }

    fun updateConfirmPassword(v: String) {
        _confirmPassword.value = v
    }


    // =========================
    // Actions
    // =========================

    fun sendOtp() {
        viewModelScope.launch {
            _loading.value = true
            delay(1200)
            _loading.value = false
            _step.value = ResetStep.OTP
            startTimer()
        }
    }


    fun verifyOtp() {
        viewModelScope.launch {
            _loading.value = true
            delay(1000)
            _loading.value = false
            _step.value = ResetStep.PASSWORD
        }
    }


    fun updatePassword() {
        viewModelScope.launch {
            _loading.value = true
            delay(1200)
            _loading.value = false
            _step.value = ResetStep.SUCCESS
        }
    }


    fun resendOtp() {
        if (_timer.value > 0) return
        startTimer()
    }


    private fun startTimer() {
        viewModelScope.launch {
            _timer.value = 30
            while (_timer.value > 0) {
                delay(1000)
                _timer.value--
            }
        }
    }
}