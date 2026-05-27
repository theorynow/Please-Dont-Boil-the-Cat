package com.theorydev.please_dont_boil_the_cat.domain.bath.usecase

import com.theorydev.please_dont_boil_the_cat.domain.bath.repository.BathRepository

class GetBathsUseCase(
    private val repository: BathRepository,
) {
    suspend operator fun invoke() = repository.getBaths()
}
