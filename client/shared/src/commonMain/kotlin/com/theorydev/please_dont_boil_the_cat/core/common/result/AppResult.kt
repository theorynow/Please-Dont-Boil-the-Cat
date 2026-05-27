package com.theorydev.please_dont_boil_the_cat.core.common.result

sealed interface AppResult<out T, out E> {
    data class Success<T>(val data: T) : AppResult<T, Nothing>
    data class Error<E>(val error: E) : AppResult<Nothing, E>
}

inline fun <T, E, R> AppResult<T, E>.map(transform: (T) -> R): AppResult<R, E> =
    when (this) {
        is AppResult.Success -> AppResult.Success(transform(data))
        is AppResult.Error -> this
    }
