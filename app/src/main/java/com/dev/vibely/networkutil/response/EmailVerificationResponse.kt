package com.dev.vibely.networkutil.response

import kotlinx.serialization.Serializable

@Serializable
data class EmailVerificationResponse(
    val emailVerificationReferenceId: String? = null,
)