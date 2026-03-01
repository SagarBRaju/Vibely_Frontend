package com.dev.vibely.networkutil.request

import kotlinx.serialization.Serializable

@Serializable
data class VerifyEmailRequest(
    val email: String,
    val otpId: String,
    val otp: String,
)