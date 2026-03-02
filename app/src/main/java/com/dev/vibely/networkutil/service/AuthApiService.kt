package com.dev.vibely.networkutil.service

import androidx.datastore.preferences.protobuf.Api
import com.dev.vibely.network.ApiRoutes
import com.dev.vibely.network.base.BaseApiService
import com.dev.vibely.networkutil.request.GetProfileRequest
import com.dev.vibely.networkutil.request.LoginEmailAndPasswordRequest
import com.dev.vibely.networkutil.request.RefreshTokenRequest
import com.dev.vibely.networkutil.request.RegisterRequest
import com.dev.vibely.networkutil.request.VerifyEmailRequest
import io.ktor.client.HttpClient
import io.ktor.client.statement.HttpResponse

class AuthApiService(
    client: HttpClient
) : BaseApiService(client) {

    suspend fun register(
        request: RegisterRequest
    ): HttpResponse {
        return post(
            url = ApiRoutes.Auth.REGISTER,
            body = request
        )
    }

    suspend fun verifyEmail(
        request: VerifyEmailRequest
    ): HttpResponse {
        return post(
            url = ApiRoutes.Auth.VERIFY_EMAIL,
            body = request
        )
    }

    suspend fun loginWithEmailAndPassword(
        request: LoginEmailAndPasswordRequest
    ): HttpResponse {
        return post(
            url = ApiRoutes.Auth.LOGIN_WITH_PASSWORD,
            body = request
        )
    }

    suspend fun refreshToken(
        request: RefreshTokenRequest
    ): HttpResponse {
        return post(
            url = ApiRoutes.Auth.REFRESH_TOKEN,
            body = request
        )
    }

    suspend fun getProfile(
        request: GetProfileRequest
    ): HttpResponse {
        return post(
            url = ApiRoutes.Auth.PROFILE,
            body = request
        )
    }
}