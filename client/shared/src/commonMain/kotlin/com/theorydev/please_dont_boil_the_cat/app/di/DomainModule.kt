package com.theorydev.please_dont_boil_the_cat.app.di

import com.theorydev.please_dont_boil_the_cat.domain.bath.usecase.GetBathsUseCase
import com.theorydev.please_dont_boil_the_cat.domain.menu.usecase.GetMenuUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetBathsUseCase(repository = get()) }
    factory { GetMenuUseCase(repository = get()) }
}
