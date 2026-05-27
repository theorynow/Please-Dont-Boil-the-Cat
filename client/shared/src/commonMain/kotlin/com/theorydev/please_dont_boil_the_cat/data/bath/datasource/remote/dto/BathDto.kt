package com.theorydev.please_dont_boil_the_cat.data.bath.datasource.remote.dto

import com.theorydev.please_dont_boil_the_cat.domain.bath.model.Bath
import kotlinx.serialization.Serializable

@Serializable
data class BathDto(
    val id: String? = null,
    val title: String? = null,
    val name: String? = null,
    val durationMinutes: Int? = null,
    val temperatureCelsius: Int? = null,
    val description: String? = null,
) {
    fun toDomain(): Bath {
        val resolvedTitle = title ?: name ?: "Bath"

        return Bath(
            id = id ?: resolvedTitle,
            title = resolvedTitle,
            durationMinutes = durationMinutes ?: 0,
            temperatureCelsius = temperatureCelsius,
            description = description.orEmpty(),
        )
    }
}
