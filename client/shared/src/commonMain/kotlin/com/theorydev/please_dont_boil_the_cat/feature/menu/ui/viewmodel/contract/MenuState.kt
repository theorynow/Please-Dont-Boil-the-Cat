package com.theorydev.please_dont_boil_the_cat.feature.menu.ui.viewmodel.contract

import androidx.compose.runtime.Immutable
import com.theorydev.please_dont_boil_the_cat.core.domain.error.DomainError
import com.theorydev.please_dont_boil_the_cat.domain.menu.model.MenuItem

@Immutable
data class MenuState(
    val isLoading: Boolean = false,
    val items: List<MenuItem> = emptyList(),
    val error: DomainError? = null,
)
