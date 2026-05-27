package com.theorydev.please_dont_boil_the_cat.data.bath.repository

import com.theorydev.please_dont_boil_the_cat.core.common.result.AppResult
import com.theorydev.please_dont_boil_the_cat.core.data.error.toDomainError
import com.theorydev.please_dont_boil_the_cat.core.domain.error.DomainResult
import com.theorydev.please_dont_boil_the_cat.data.bath.datasource.BathSource
import com.theorydev.please_dont_boil_the_cat.domain.bath.model.Bath
import com.theorydev.please_dont_boil_the_cat.domain.bath.repository.BathRepository

class BathRepositoryImpl(
    private val source: BathSource,
) : BathRepository {
    override suspend fun getBaths(): DomainResult<List<Bath>> =
        when (val result = source.getBaths()) {
            is AppResult.Success -> AppResult.Success(result.data.map { it.toDomain() })
            is AppResult.Error -> AppResult.Error(result.error.toDomainError())
        }
}
