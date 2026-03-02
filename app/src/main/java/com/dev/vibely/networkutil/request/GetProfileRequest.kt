package com.dev.vibely.networkutil.request

import kotlinx.serialization.Serializable

@Serializable
data class GetProfileRequest(
    val userId: String,
)