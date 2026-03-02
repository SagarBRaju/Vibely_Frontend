package com.dev.vibely.network

object ApiRoutes {

    private const val API_VERSION = "api/v1"

    object Auth {
        private const val BASE = "$API_VERSION/auth"

        const val REGISTER = "$BASE/register"
        const val VERIFY_EMAIL = "$BASE/verifyEmail"
        const val LOGIN_WITH_PASSWORD = "$BASE/loginWithPassword"
        const val REFRESH_TOKEN = "$BASE/refreshToken"
        const val PROFILE = "${BASE}/profile"
    }

    object User {
        private const val BASE = "$API_VERSION/user"


        const val UPDATE_PROFILE = "$BASE/update"
    }
}