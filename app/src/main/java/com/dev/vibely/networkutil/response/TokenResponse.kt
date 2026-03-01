package com.dev.vibely.networkutil.response;

import kotlinx.serialization.Serializable

@Serializable
data class TokenResponse(
    val accessToken: String? = null,
    val refreshToken: String? = null,
    val userId: String? = null,
)
