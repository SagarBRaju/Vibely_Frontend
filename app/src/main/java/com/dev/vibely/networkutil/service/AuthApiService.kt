package com.dev.vibely.networkutil.service

import com.dev.vibely.network.base.BaseApiService
import com.dev.vibely.networkutil.request.LoginEmailAndPasswordRequest
import com.dev.vibely.networkutil.request.RegisterRequest
import com.dev.vibely.networkutil.request.VerifyEmailRequest
import io.ktor.client.HttpClient
import io.ktor.client.statement.HttpResponse

class AuthApiService(
    client: HttpClient
) : BaseApiService(client) {

    private val AUTH_BASE_URI = "api/v1/auth"
    private val REGISTER_URI = "$AUTH_BASE_URI/register"
    private val VERIFY_EMAIL = "$AUTH_BASE_URI/verifyEmail"
    private val LOGIN_WITH_EMAIL_AND_PASSWORD = "$AUTH_BASE_URI/loginWithPassword"

    suspend fun register(
        request: RegisterRequest
    ): HttpResponse {
        return post(
            url = REGISTER_URI,
            body = request
        )
    }

    suspend fun verifyEmail(
        request: VerifyEmailRequest
    ): HttpResponse {
        return post(
            url = VERIFY_EMAIL,
            body = request
        )
    }

    suspend fun loginWithEmailAndPassword(
        request: LoginEmailAndPasswordRequest
    ): HttpResponse {
        return post(
            url = LOGIN_WITH_EMAIL_AND_PASSWORD,
            body = request
        )
    }
}