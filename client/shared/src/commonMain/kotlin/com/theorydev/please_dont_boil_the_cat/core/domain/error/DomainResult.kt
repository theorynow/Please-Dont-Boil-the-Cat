package com.theorydev.please_dont_boil_the_cat.core.domain.error

import com.theorydev.please_dont_boil_the_cat.core.common.result.AppResult

typealias DomainResult<T> = AppResult<T, DomainError>
