package com.theorydev.please_dont_boil_the_cat.app.di

import com.theorydev.please_dont_boil_the_cat.core.network.client.HttpClientFactory
import com.theorydev.please_dont_boil_the_cat.core.network.config.defaultNetworkConfig
import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val networkModule = module {
    single<Json> {
        Json {
            ignoreUnknownKeys = true
            isLenient = true
            encodeDefaults = true
            explicitNulls = false
        }
    }

    single { defaultNetworkConfig() }

    single<HttpClient> {
        HttpClientFactory.create(
            json = get(),
            networkConfig = get(),
        )
    }
}
