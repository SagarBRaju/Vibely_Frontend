package com.dev.vibely.network.base

import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*

abstract class BaseApiService(
    private val client: HttpClient
) {
    protected suspend fun post(
        url: String,
        body: Any
    ): HttpResponse {
        return client.post(url) {
            setBody(body)
        }
    }

    protected suspend fun get(
        url: String
    ): HttpResponse {

        return client.get(url)
    }

    protected suspend fun put(
        url: String,
        body: Any
    ): HttpResponse {

        return client.put(url) {
            setBody(body)
        }
    }

    protected suspend fun delete(
        url: String
    ): HttpResponse {
        return client.delete(url)
    }
}