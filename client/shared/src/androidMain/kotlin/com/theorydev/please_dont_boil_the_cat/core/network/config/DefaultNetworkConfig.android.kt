package com.theorydev.please_dont_boil_the_cat.core.network.config

actual fun defaultNetworkConfig(): NetworkConfig =
    NetworkConfig(
        host = "10.0.2.2",
        port = 8080,
        scheme = "http",
    )
