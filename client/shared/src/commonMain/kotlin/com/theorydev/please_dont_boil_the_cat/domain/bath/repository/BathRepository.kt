package com.theorydev.please_dont_boil_the_cat.domain.bath.repository

import com.theorydev.please_dont_boil_the_cat.core.domain.error.DomainResult
import com.theorydev.please_dont_boil_the_cat.domain.bath.model.Bath

interface BathRepository {
    suspend fun getBaths(): DomainResult<List<Bath>>
}
