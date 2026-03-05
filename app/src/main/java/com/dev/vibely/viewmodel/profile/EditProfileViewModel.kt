package com.dev.vibely.viewmodel.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EditProfileViewModel : ViewModel() {

    private val _state = MutableStateFlow(EditProfileState())
    val state = _state.asStateFlow()

    fun updateFirstName(v: String) {
        _state.value = _state.value.copy(firstName = v)
    }

    fun updateLastName(v: String) {
        _state.value = _state.value.copy(lastName = v)
    }

    fun updatePhone(v: String) {
        _state.value = _state.value.copy(phone = v)
    }

    fun updateAddress(v: String) {
        _state.value = _state.value.copy(address = v)
    }

    fun saveProfile() {

        val s = _state.value

        if (s.firstName.isBlank()) {
            _state.value = s.copy(firstNameError = "First name required")
            return
        }

        if (s.lastName.isBlank()) {
            _state.value = s.copy(lastNameError = "Last name required")
            return
        }

        _state.value = s.copy(loading = true)
    }

    private val _passwordState = MutableStateFlow(ChangePasswordState())
    val passwordState = _passwordState.asStateFlow()

    fun updateOldPassword(value: String) {

        _passwordState.value = _passwordState.value.copy(
            oldPassword = value,
            oldPasswordError = null
        )
    }

    fun updateNewPassword(value: String) {

        _passwordState.value = _passwordState.value.copy(
            newPassword = value,
            newPasswordError = null
        )
    }

    fun changePassword() {

        val state = _passwordState.value

        if (state.oldPassword.isBlank()) {

            _passwordState.value = state.copy(
                oldPasswordError = "Old password required"
            )
            return
        }

        if (state.newPassword.length < 8) {

            _passwordState.value = state.copy(
                newPasswordError = "Password must be 8 characters"
            )
            return
        }

        _passwordState.value = state.copy(loading = true)

        viewModelScope.launch {

            delay(2000)

            _passwordState.value = state.copy(
                loading = false,
                success = true
            )
        }
    }
}