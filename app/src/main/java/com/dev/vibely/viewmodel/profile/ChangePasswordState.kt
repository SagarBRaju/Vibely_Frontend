package com.dev.vibely.viewmodel.profile

data class ChangePasswordState(

    val email: String = "demo@gmail.com",

    val oldPassword: String = "",
    val newPassword: String = "",

    val oldPasswordError: String? = null,
    val newPasswordError: String? = null,

    val loading: Boolean = false,
    val success: Boolean = false
)