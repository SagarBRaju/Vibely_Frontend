package com.dev.vibely.network.client

import io.ktor.http.URLProtocol

object ClientConfig {
    const val HOST = "192.168.1.8"

    const val PORT = 8080

    val PROTOCOL = URLProtocol.HTTP
}