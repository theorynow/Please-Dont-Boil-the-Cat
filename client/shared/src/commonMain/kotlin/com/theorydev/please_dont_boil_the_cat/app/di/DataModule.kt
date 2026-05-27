package com.theorydev.please_dont_boil_the_cat.app.di

import com.theorydev.please_dont_boil_the_cat.data.bath.datasource.BathSource
import com.theorydev.please_dont_boil_the_cat.data.bath.datasource.remote.RemoteBathSource
import com.theorydev.please_dont_boil_the_cat.data.bath.repository.BathRepositoryImpl
import com.theorydev.please_dont_boil_the_cat.data.menu.datasource.MenuSource
import com.theorydev.please_dont_boil_the_cat.data.menu.datasource.remote.RemoteMenuSource
import com.theorydev.please_dont_boil_the_cat.data.menu.repository.MenuRepositoryImpl
import com.theorydev.please_dont_boil_the_cat.domain.bath.repository.BathRepository
import com.theorydev.please_dont_boil_the_cat.domain.menu.repository.MenuRepository
import org.koin.dsl.module

val dataModule = module {
    single<BathSource> { RemoteBathSource(client = get(), json = get()) }
    single<BathRepository> { BathRepositoryImpl(source = get()) }

    single<MenuSource> { RemoteMenuSource(client = get(), json = get()) }
    single<MenuRepository> { MenuRepositoryImpl(source = get()) }
}
