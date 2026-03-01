package com.dev.vibely.network.base.res

sealed interface NetworkResult<out T> {

    data class Success<T>(
        val data: T? = null,
        val code: Int,
        val success: Boolean,
    ) : NetworkResult<T>

    data class Error(
        val message: String,
        val code: Int? = null,
        val success: Boolean
    ) : NetworkResult<Nothing>

    object Loading : NetworkResult<Nothing>

    object Idle : NetworkResult<Nothing>
}