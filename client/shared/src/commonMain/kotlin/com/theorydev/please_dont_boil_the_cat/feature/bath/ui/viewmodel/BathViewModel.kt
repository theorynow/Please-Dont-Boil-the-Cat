package com.theorydev.please_dont_boil_the_cat.feature.bath.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.theorydev.please_dont_boil_the_cat.core.common.result.AppResult
import com.theorydev.please_dont_boil_the_cat.domain.bath.usecase.GetBathsUseCase
import com.theorydev.please_dont_boil_the_cat.feature.bath.ui.viewmodel.contract.BathState
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.container

class BathViewModel(
    private val getBathsUseCase: GetBathsUseCase,
) : ViewModel(), ContainerHost<BathState, Nothing> {
    override val container = viewModelScope.container<BathState, Nothing>(BathState())

    init {
        loadBaths()
    }

    fun loadBaths() = intent {
        if (state.isLoading) return@intent

        reduce { state.copy(isLoading = true, error = null) }

        when (val result = getBathsUseCase()) {
            is AppResult.Success -> reduce {
                state.copy(
                    isLoading = false,
                    baths = result.data,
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
