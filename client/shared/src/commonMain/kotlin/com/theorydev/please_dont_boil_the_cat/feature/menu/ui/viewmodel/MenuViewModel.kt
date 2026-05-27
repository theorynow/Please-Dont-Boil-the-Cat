package com.theorydev.please_dont_boil_the_cat.feature.menu.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.theorydev.please_dont_boil_the_cat.core.common.result.AppResult
import com.theorydev.please_dont_boil_the_cat.domain.menu.usecase.GetMenuUseCase
import com.theorydev.please_dont_boil_the_cat.feature.menu.ui.viewmodel.contract.MenuState
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.container

class MenuViewModel(
    private val getMenuUseCase: GetMenuUseCase,
) : ViewModel(), ContainerHost<MenuState, Nothing> {
    override val container = viewModelScope.container<MenuState, Nothing>(MenuState())

    init {
        loadMenu()
    }

    fun loadMenu() = intent {
        if (state.isLoading) return@intent

        reduce { state.copy(isLoading = true, error = null) }

        when (val result = getMenuUseCase()) {
            is AppResult.Success -> reduce {
                state.copy(
                    isLoading = false,
                    items = result.data,
                    error = null,
                )
            }

            is AppResult.Error -> reduce {
                state.copy(
                    isLoading = false,
                    error = result.error,
                )
            }
        }
    }
}
