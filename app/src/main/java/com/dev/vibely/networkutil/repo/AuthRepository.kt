package com.dev.vibely.networkutil.repo

import com.dev.vibely.network.base.BaseApiCaller
import com.dev.vibely.network.base.res.NetworkResult
import com.dev.vibely.networkutil.request.GetProfileRequest
import com.dev.vibely.networkutil.request.LoginEmailAndPasswordRequest
import com.dev.vibely.networkutil.request.RefreshTokenRequest
import com.dev.vibely.networkutil.request.RegisterRequest
import com.dev.vibely.networkutil.request.VerifyEmailRequest
import com.dev.vibely.networkutil.response.EmailVerificationResponse
import com.dev.vibely.networkutil.response.ProfileResponse
import com.dev.vibely.networkutil.response.RegisterResponse
import com.dev.vibely.networkutil.response.TokenResponse
import com.dev.vibely.networkutil.service.AuthApiService

class AuthRepository(
    private val authApiService: AuthApiService
) {
    suspend fun register(
        request: RegisterRequest
    ): NetworkResult<RegisterResponse> {
        return BaseApiCaller.execute {
            authApiService.register(request)
        }
    }

    suspend fun verifyEmail(
        request: VerifyEmailRequest
    ): NetworkResult<EmailVerificationResponse> {
        return BaseApiCaller.execute {
            authApiService.verifyEmail(request)
        }
    }

    suspend fun loginWithEmailAndPassword(
        request: LoginEmailAndPasswordRequest
    ): NetworkResult<TokenResponse> {
        return BaseApiCaller.execute {
            authApiService.loginWithEmailAndPassword(request)
        }
    }

    suspend fun refreshToken(
       request: RefreshTokenRequest
    ): NetworkResult<TokenResponse> {
        return BaseApiCaller.execute {
            authApiService.refreshToken(request)
        }
    }

    suspend fun getProfile(
        request: GetProfileRequest
    ): NetworkResult<ProfileResponse> {
        return BaseApiCaller.execute {
            authApiService.getProfile(request)
        }
    }
}