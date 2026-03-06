package com.yeyosystem.discogs.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// Provides the configured Ktor HTTP client
fun provideHttpClient(): HttpClient {
    return HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true
            })
        }

        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    println("Ktor -> $message")
                }
            }
            level = LogLevel.ALL
        }

        defaultRequest {
            url("https://api.discogs.com/")
            header("User-Agent", "DiscogsAndroidApp/1.0")
            header("Authorization", "Discogs token=bOybBrOskWiQfuitEmflRwXvCIUShRPRNZVxlrRb")
        }
    }
}