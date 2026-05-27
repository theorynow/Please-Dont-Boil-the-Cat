package com.theorydev.please_dont_boil_the_cat.data.menu.repository

import com.theorydev.please_dont_boil_the_cat.core.common.result.AppResult
import com.theorydev.please_dont_boil_the_cat.core.data.error.toDomainError
import com.theorydev.please_dont_boil_the_cat.core.domain.error.DomainResult
import com.theorydev.please_dont_boil_the_cat.data.menu.datasource.MenuSource
import com.theorydev.please_dont_boil_the_cat.domain.menu.model.MenuItem
import com.theorydev.please_dont_boil_the_cat.domain.menu.repository.MenuRepository

class MenuRepositoryImpl(
    private val source: MenuSource,
) : MenuRepository {
    override suspend fun getMenu(): DomainResult<List<MenuItem>> =
        when (val result = source.getMenu()) {
            is AppResult.Success -> AppResult.Success(result.data.map { it.toDomain() })
            is AppResult.Error -> AppResult.Error(result.error.toDomainError())
        }
}
