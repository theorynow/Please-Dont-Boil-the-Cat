package com.theorydev.please_dont_boil_the_cat.data.menu.datasource

import com.theorydev.please_dont_boil_the_cat.core.network.result.NetworkResult
import com.theorydev.please_dont_boil_the_cat.data.menu.datasource.remote.dto.MenuItemDto

interface MenuSource {
    suspend fun getMenu(): NetworkResult<List<MenuItemDto>>
}
