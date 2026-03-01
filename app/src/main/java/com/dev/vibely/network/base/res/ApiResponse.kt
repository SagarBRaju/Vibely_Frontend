package com.dev.vibely.network.base.res

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(

    val status: Boolean = false,

    val message: String? = null,

    val data: T? = null,

    val errorType: String? = null,

    val errorCode: String? = null,

    val errorDescription: String? = null,
)