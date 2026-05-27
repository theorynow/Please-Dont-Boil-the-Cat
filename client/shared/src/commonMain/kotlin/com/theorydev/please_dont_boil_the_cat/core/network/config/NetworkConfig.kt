package com.theorydev.please_dont_boil_the_cat.core.network.config

data class NetworkConfig(
    val host: String,
    val port: Int = 443,
    val scheme: String = "https",
    val basePath: String = "v1/",
    val isLoggingEnabled: Boolean = true,
)
