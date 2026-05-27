package com.theorydev.please_dont_boil_the_cat.domain.menu.repository

import com.theorydev.please_dont_boil_the_cat.core.domain.error.DomainResult
import com.theorydev.please_dont_boil_the_cat.domain.menu.model.MenuItem

interface MenuRepository {
    suspend fun getMenu(): DomainResult<List<MenuItem>>
}
