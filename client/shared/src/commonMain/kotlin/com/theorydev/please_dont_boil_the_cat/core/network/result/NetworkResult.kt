package com.theorydev.please_dont_boil_the_cat.core.network.result

import com.theorydev.please_dont_boil_the_cat.core.common.result.AppResult
import com.theorydev.please_dont_boil_the_cat.core.network.error.NetworkError

typealias NetworkResult<T> = AppResult<T, NetworkError>
