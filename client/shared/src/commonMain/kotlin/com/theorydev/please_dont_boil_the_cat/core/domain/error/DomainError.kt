package com.theorydev.please_dont_boil_the_cat.core.domain.error

sealed interface DomainError {
    data object NoInternet : DomainError
    data object Unauthorized : DomainError
    data object NotFound : DomainError
    data object Timeout : DomainError
    data object Server : DomainError
    data object Serialization : DomainError
    data class Unknown(val message: String? = null) : DomainError
}
