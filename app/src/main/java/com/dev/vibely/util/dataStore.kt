package com.dev.vibely.util

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("user_session")

class SessionManager(private val context: Context) {

    private val Context.dataStore by preferencesDataStore(name = "auth_prefs")

    companion object {
        val IS_FIRST_LAUNCH = booleanPreferencesKey("is_first_launch")
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val USER_ID = stringPreferencesKey("user_id")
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
            it[IS_FIRST_LAUNCH] = false
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit {
            it.remove(ACCESS_TOKEN)
            it.remove(REFRESH_TOKEN)
            it.remove(USER_ID)
        }
    }

    val authFlow: Flow<Triple<Boolean, String?, String?>> =
        context.dataStore.data.map { prefs ->
            Triple(
                prefs[IS_FIRST_LAUNCH] ?: true,
                prefs[ACCESS_TOKEN],
                prefs[REFRESH_TOKEN]
            )
        }
}