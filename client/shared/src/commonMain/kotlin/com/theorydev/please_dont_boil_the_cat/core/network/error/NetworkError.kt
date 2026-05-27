package com.theorydev.please_dont_boil_the_cat.core.network.error

sealed interface NetworkError {
    data object NoInternet : NetworkError
    data object Unauthorized : NetworkError
    data object NotFound : NetworkError
    data object Timeout : NetworkError
    data object TooManyRequests : NetworkError
    data object Server : NetworkError
    data object Serialization : NetworkError
    data class Http(val code: Int, val message: String? = null) : NetworkError
    data class Unknown(val message: String? = null) : NetworkError
}
