package com.theorydev.please_dont_boil_the_cat.core.network.error

import kotlinx.serialization.Serializable

@Serializable
data class ApiErrorDto(
    val message: String? = null,
    val error: String? = null,
    val detail: String? = null,
)
