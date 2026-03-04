package com.dev.vibely.util

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("user_session")

class SessionManager(private val context: Context) {

    private val Context.dataStore by preferencesDataStore(name = "auth_prefs")

    companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val USER_ID = stringPreferencesKey("user_id")
        val IS_FIRST_LAUNCH = booleanPreferencesKey("is_first_launch")
    }

    suspend fun setFirstLaunchCompleted() {
        context.dataStore.edit {
            it[IS_FIRST_LAUNCH] = false
        }
    }

    suspend fun saveUserSession(
        accessToken: String,
        refreshToken: String,
        userId: String
    ) {
        context.dataStore.edit {
            it[ACCESS_TOKEN] = accessToken
            it[REFRESH_TOKEN] = refreshToken
            it[USER_ID] = userId
        }
    }

    suspend fun updateUserSession(
        accessToken: String,
        refreshToken: String,
        userId: String
    ) {
        context.dataStore.edit {
            it[ACCESS_TOKEN] = accessToken
            it[REFRESH_TOKEN] = refreshToken
            it[USER_ID] = userId
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit {
            it.remove(ACCESS_TOKEN)
            it.remove(REFRESH_TOKEN)
            it.remove(USER_ID)
            it.remove(IS_FIRST_LAUNCH)
        }
    }

    val authFlow: Flow<Pair<String?, String?>> =
        context.dataStore.data.map { prefs ->
            Pair(
                prefs[ACCESS_TOKEN],
                prefs[REFRESH_TOKEN]
            )
        }

    suspend fun isFirstLaunch(): Boolean {
        return context.dataStore.data.first()[IS_FIRST_LAUNCH] ?: true
    }
    suspend fun getAccessToken(): String? {
        return authFlow.first().first
    }

    suspend fun getRefreshToken(): String? {
        return authFlow.first().second
    }

    suspend fun getUserId(): String? {
        return context.dataStore.data.first()[USER_ID]
    }
}