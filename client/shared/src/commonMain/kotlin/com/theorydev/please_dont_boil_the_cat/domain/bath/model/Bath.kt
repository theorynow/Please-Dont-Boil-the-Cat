package com.theorydev.please_dont_boil_the_cat.domain.bath.model

data class Bath(
    val id: String,
    val title: String,
    val durationMinutes: Int,
    val temperatureCelsius: Int?,
    val description: String,
)
