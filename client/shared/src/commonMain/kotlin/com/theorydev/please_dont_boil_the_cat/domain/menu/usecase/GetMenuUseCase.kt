package com.theorydev.please_dont_boil_the_cat.domain.menu.usecase

import com.theorydev.please_dont_boil_the_cat.domain.menu.repository.MenuRepository

class GetMenuUseCase(
    private val repository: MenuRepository,
) {
    suspend operator fun invoke() = repository.getMenu()
}
