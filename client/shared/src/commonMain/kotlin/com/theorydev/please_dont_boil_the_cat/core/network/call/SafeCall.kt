package com.theorydev.please_dont_boil_the_cat.core.network.call

import com.theorydev.please_dont_boil_the_cat.core.common.result.AppResult
import com.theorydev.please_dont_boil_the_cat.core.network.error.ApiErrorDto
import com.theorydev.please_dont_boil_the_cat.core.network.error.NetworkError
import com.theorydev.please_dont_boil_the_cat.core.network.result.NetworkResult
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.json.Json

suspend inline fun <reified T> safeCall(
    json: Json,
    timeoutMillis: Long = 25_000L,
    crossinline execute: suspend () -> HttpResponse,
): NetworkResult<T> {
    val response = try {
        withTimeout(timeoutMillis) {
            execute()
        }
    } catch (_: TimeoutCancellationException) {
        return AppResult.Error(NetworkError.Timeout)
    } catch (throwable: Throwable) {
        currentCoroutineContext().ensureActive()
        return AppResult.Error(throwable.toNetworkError())
    }

    return responseToResult(response, json)
}

suspend inline fun <reified T> responseToResult(
    response: HttpResponse,
    json: Json,
): NetworkResult<T> {
    val code = response.status.value
    val text = runCatching { response.bodyAsText() }.getOrElse { "" }

    return if (code in 200..299) {
        if (T::class == Unit::class) {
            @Suppress("UNCHECKED_CAST")
            AppResult.Success(Unit as T)
        } else {
            runCatching {
                json.decodeFromString<T>(text)
            }.fold(
                onSuccess = { AppResult.Success(it) },
                onFailure = { AppResult.Error(NetworkError.Serialization) },
            )
        }
    } else {
        val apiError = runCatching {
            json.decodeFromString<ApiErrorDto>(text)
        }.getOrNull()

        val message = apiError?.message ?: apiError?.error ?: apiError?.detail
        val error = when (code) {
            401 -> NetworkError.Unauthorized
            404 -> NetworkError.NotFound
            408 -> NetworkError.Timeout
            429 -> NetworkError.TooManyRequests
            in 500..599 -> NetworkError.Server
            else -> NetworkError.Http(code = code, message = message)
        }

        AppResult.Error(error)
    }
}

fun Throwable.toNetworkError(): NetworkError {
    val messageChain = buildList {
        message?.let(::add)
        cause?.message?.let(::add)
    }
    val normalizedMessage = messageChain.joinToString(separator = " ").lowercase()

    return when {
        "failed to fetch" in normalizedMessage || "fail to fetch" in normalizedMessage ->
            NetworkError.NoInternet

        "network" in normalizedMessage || "unresolved" in normalizedMessage ->
            NetworkError.NoInternet

        else -> NetworkError.Unknown(message)
    }
}
