package com.theorydev.please_dont_boil_the_cat.data.menu.datasource.remote.dto

import com.theorydev.please_dont_boil_the_cat.domain.menu.model.MenuItem
import kotlinx.serialization.Serializable

@Serializable
data class MenuItemDto(
    val id: String? = null,
    val title: String? = null,
    val name: String? = null,
    val description: String? = null,
    val priceLabel: String? = null,
    val price: String? = null,
) {
    fun toDomain(): MenuItem {
        val resolvedTitle = title ?: name ?: "Menu item"

        return MenuItem(
            id = id ?: resolvedTitle,
            title = resolvedTitle,
            description = description.orEmpty(),
            priceLabel = priceLabel ?: price,
        )
    }
}
