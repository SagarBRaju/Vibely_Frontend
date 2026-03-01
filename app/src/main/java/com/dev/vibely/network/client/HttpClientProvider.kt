package com.dev.vibely.network.client

import android.util.Log
import com.dev.vibely.util.AppModule
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json

object HttpClientProvider {

    val client: HttpClient by lazy {

        HttpClient(OkHttp) {

            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        encodeDefaults = true
                    }
                )
            }

            install(Logging) {
                level = LogLevel.ALL
                logger = object : Logger {
                    override fun log(message: String) {
                        Log.i("KtorAPI", message)
                    }
                }
            }

            install(HttpTimeout) {
                requestTimeoutMillis = 15000
                connectTimeoutMillis = 15000
                socketTimeoutMillis = 15000
            }

            install(DefaultRequest) {

                url {
                    protocol = ClientConfig.PROTOCOL
                    host = ClientConfig.HOST
                    port = ClientConfig.PORT
                }

                header(HttpHeaders.ContentType, ContentType.Application.Json)

                val token = runBlocking {
                    AppModule.sessionManager.authFlow.first().second
                }

                header("Authorization", "Bearer $token")
            }

            expectSuccess = false
        }
    }
}