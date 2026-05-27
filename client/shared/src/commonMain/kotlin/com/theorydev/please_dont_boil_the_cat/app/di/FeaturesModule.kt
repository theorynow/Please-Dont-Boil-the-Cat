package com.theorydev.please_dont_boil_the_cat.app.di

import com.theorydev.please_dont_boil_the_cat.app.navigation.GlobalFeatureEntry
import com.theorydev.please_dont_boil_the_cat.feature.bath.navigation.BathEntryImpl
import com.theorydev.please_dont_boil_the_cat.feature.bath.ui.viewmodel.BathViewModel
import com.theorydev.please_dont_boil_the_cat.feature.menu.navigation.MenuEntryImpl
import com.theorydev.please_dont_boil_the_cat.feature.menu.ui.viewmodel.MenuViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.core.qualifier.named
import org.koin.dsl.module

val featuresModule = module {
    single { BathEntryImpl() }
    single { MenuEntryImpl() }

    single<GlobalFeatureEntry>(named("BathEntry")) { get<BathEntryImpl>() }
    single<GlobalFeatureEntry>(named("MenuEntry")) { get<MenuEntryImpl>() }

    viewModelOf(::BathViewModel)
    viewModelOf(::MenuViewModel)
}
