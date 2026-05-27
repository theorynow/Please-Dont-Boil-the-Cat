package com.theorydev.please_dont_boil_the_cat.core.network.client

import com.theorydev.please_dont_boil_the_cat.core.network.config.NetworkConfig
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.http.path
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {
    fun create(
        json: Json,
        networkConfig: NetworkConfig,
    ): HttpClient {
        return HttpClient {
            expectSuccess = false

            defaultRequest {
                contentType(ContentType.Application.Json)
                url {
                    protocol = when (networkConfig.scheme.lowercase()) {
                        "https" -> URLProtocol.HTTPS
                        else -> URLProtocol.HTTP
                    }
                    host = networkConfig.host
                    if (networkConfig.port > 0) {
                        port = networkConfig.port
                    }
                    path(networkConfig.basePath)
                }
            }

            install(ContentNegotiation) {
                json(json)
            }

            install(HttpTimeout) {
                socketTimeoutMillis = 20_000L
                requestTimeoutMillis = 20_000L
                connectTimeoutMillis = 20_000L
            }

            install(Logging) {
                level = if (networkConfig.isLoggingEnabled) LogLevel.ALL else LogLevel.NONE
            }
        }
    }
}
