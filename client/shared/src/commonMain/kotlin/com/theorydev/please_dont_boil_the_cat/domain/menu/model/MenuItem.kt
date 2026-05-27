package com.theorydev.please_dont_boil_the_cat.domain.menu.model

data class MenuItem(
    val id: String,
    val title: String,
    val description: String,
    val priceLabel: String?,
)
