package com.dev.vibely.network.base

import android.annotation.SuppressLint
import com.dev.vibely.network.base.res.ApiResponse
import com.dev.vibely.network.base.res.NetworkResult
import io.ktor.client.call.*
import io.ktor.client.statement.*

object BaseApiCaller {

    @SuppressLint("SuspiciousIndentation")
    suspend inline fun <reified T> execute(
        crossinline apiCall: suspend () -> HttpResponse
    ): NetworkResult<T> {

        return try {
            val response = apiCall()
            val statusCode = response.status.value
            val apiResponse = response.body<ApiResponse<T>>()
                if (apiResponse.status) {
                    if (apiResponse.data != null) {

                    NetworkResult.Success(
                        data = apiResponse.data,
                        code = statusCode,
                        success = true
                    )

                } else {
                    NetworkResult.Error(
                        message = apiResponse.errorDescription
                            ?: "Empty response",
                        code = statusCode,
                        success = false
                    )
                }

            } else {
                NetworkResult.Error(
                    message =
                    apiResponse.errorDescription
                        ?: apiResponse.errorType
                        ?: "Unknown error",

                    code = statusCode,
                    success = false
                )
            }

        } catch (e: Exception) {
            NetworkResult.Error(
                message = e.message ?: "Network error",
                success = false
            )
        }
    }
}