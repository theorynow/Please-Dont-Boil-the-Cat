package com.theorydev.please_dont_boil_the_cat.feature.bath.ui.viewmodel.contract

import androidx.compose.runtime.Immutable
import com.theorydev.please_dont_boil_the_cat.core.domain.error.DomainError
import com.theorydev.please_dont_boil_the_cat.domain.bath.model.Bath

@Immutable
data class BathState(
    val isLoading: Boolean = false,
    val baths: List<Bath> = emptyList(),
    val error: DomainError? = null,
)
