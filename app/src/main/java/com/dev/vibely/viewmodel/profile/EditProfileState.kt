package com.dev.vibely.viewmodel.profile

data class EditProfileState(

    val firstName: String = "",
    val lastName: String = "",
    val email: String = "demo@gmail.com",
    val phone: String = "",
    val address: String = "",

    val firstNameError: String? = null,
    val lastNameError: String? = null,

    val loading: Boolean = false
)