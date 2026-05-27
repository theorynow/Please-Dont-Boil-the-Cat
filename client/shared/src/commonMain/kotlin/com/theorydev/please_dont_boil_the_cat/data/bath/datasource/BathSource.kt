package com.theorydev.please_dont_boil_the_cat.data.bath.datasource

import com.theorydev.please_dont_boil_the_cat.core.network.result.NetworkResult
import com.theorydev.please_dont_boil_the_cat.data.bath.datasource.remote.dto.BathDto

interface BathSource {
    suspend fun getBaths(): NetworkResult<List<BathDto>>
}
