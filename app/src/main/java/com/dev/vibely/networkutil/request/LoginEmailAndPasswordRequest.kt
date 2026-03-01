package com.dev.vibely.networkutil.request

import kotlinx.serialization.Serializable

@Serializable
data class LoginEmailAndPasswordRequest(
    val email: String,
    val password: String,
)