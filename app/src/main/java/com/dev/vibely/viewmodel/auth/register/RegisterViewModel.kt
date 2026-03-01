package com.dev.vibely.viewmodel.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.vibely.util.AppModule
import com.dev.vibely.network.base.res.NetworkResult
import com.dev.vibely.networkutil.repo.AuthRepository
import com.dev.vibely.networkutil.request.RegisterRequest
import com.dev.vibely.networkutil.response.RegisterResponse
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class RegisterViewModel() : ViewModel() {

    private val authRepository: AuthRepository = AppModule.authRepository

    private val emailRegex =
        Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")

    private val passwordRegex =
        Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$")

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword = _confirmPassword.asStateFlow()

    private val _emailError = MutableStateFlow<String?>(null)
    val emailError = _emailError.asStateFlow()

    private val _passwordError = MutableStateFlow<String?>(null)
    val passwordError = _passwordError.asStateFlow()

    private val _confirmPasswordError = MutableStateFlow<String?>(null)
    val confirmPasswordError = _confirmPasswordError.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _agreeTerms = MutableStateFlow(false)
    val agreeTerms = _agreeTerms.asStateFlow()

    val isFormValid: StateFlow<Boolean> =
        combine(
            _email,
            _password,
            _confirmPassword,
            _emailError,
            _passwordError,
            _confirmPasswordError,
            _loading
        ) { values ->
            val email = values[0] as String
            val password = values[1] as String
            val confirmPassword = values[2] as String
            val emailError = values[3] as String?
            val passwordError = values[4] as String?
            val confirmPasswordError = values[5] as String?
            val loading = values[6] as Boolean

            email.isNotBlank() &&
                    password.isNotBlank() &&
                    confirmPassword.isNotBlank() &&
                    emailError == null &&
                    passwordError == null &&
                    confirmPasswordError == null &&
                    !loading

        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    fun updateEmail(value: String) {
        _email.value = value

        _emailError.value =
            when {
                value.isEmpty() ->
                    "Email required"

                !emailRegex.matches(value) ->
                    "Invalid email format"

                else -> null
            }
    }

    fun updatePassword(value: String) {
        _password.value = value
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
        validateConfirmPassword()
    }

    fun updateConfirmPassword(value: String) {
        _confirmPassword.value = value
        validateConfirmPassword()
    }

    private fun validateConfirmPassword() {
        _confirmPasswordError.value =
            when {
                _confirmPassword.value.isEmpty() ->
                    "Confirm password required"

                _confirmPassword.value != _password.value ->
                    "Passwords do not match"

                else -> null
            }
    }

    fun updateAgreeTerms(value: Boolean) {
        _agreeTerms.value = value
    }

    private val _registerState =
        MutableStateFlow<NetworkResult<RegisterResponse>?>(null)

    val registerState =
        _registerState.asStateFlow()

    fun register() {
        viewModelScope.launch {
            _registerState.value =
                NetworkResult.Loading
            val result =
                authRepository.register(
                    RegisterRequest(
                        email = email.value,
                        password = password.value,
                        confirmPassword = confirmPassword.value
                    )
                )
            _registerState.value = result
        }
    }


    fun reset() {
        viewModelScope.launch {
            delay(2000)
            _email.value = ""
            _password.value = ""
            _confirmPassword.value = ""
            _emailError.value = null
            _passwordError.value = null
            _confirmPasswordError.value = null
            _registerState.value = null
            _agreeTerms.value = false
        }
    }
}