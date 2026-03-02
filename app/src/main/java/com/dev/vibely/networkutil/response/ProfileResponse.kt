package com.dev.vibely.networkutil.response

import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponse(
    val createdAt: String,
    val email: String,
    val emailVerified: Boolean,
    val id: Int,
    val mobile: String?=null,
    val mobileVerified: Boolean,
    val password: String,
    val updatedAt: String,
    val userId: String
)