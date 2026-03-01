package com.dev.vibely.networkutil.response

import kotlinx.serialization.Serializable

@Serializable
data class RegisterResponse(
    val userId: String? = null,
    val otpId: String? = null,
    val email: String? = null
)