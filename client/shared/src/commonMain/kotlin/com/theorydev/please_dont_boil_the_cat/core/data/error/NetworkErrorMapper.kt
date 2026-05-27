package com.theorydev.please_dont_boil_the_cat.core.data.error

import com.theorydev.please_dont_boil_the_cat.core.domain.error.DomainError
import com.theorydev.please_dont_boil_the_cat.core.network.error.NetworkError

fun NetworkError.toDomainError(): DomainError =
    when (this) {
        NetworkError.NoInternet -> DomainError.NoInternet
        NetworkError.Unauthorized -> DomainError.Unauthorized
        NetworkError.NotFound -> DomainError.NotFound
        NetworkError.Timeout -> DomainError.Timeout
        NetworkError.TooManyRequests -> DomainError.Server
        NetworkError.Server -> DomainError.Server
        NetworkError.Serialization -> DomainError.Serialization
        is NetworkError.Http -> DomainError.Unknown(message)
        is NetworkError.Unknown -> DomainError.Unknown(message)
    }
