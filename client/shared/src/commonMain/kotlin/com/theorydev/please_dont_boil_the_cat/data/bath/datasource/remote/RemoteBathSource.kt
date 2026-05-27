package com.theorydev.please_dont_boil_the_cat.data.bath.datasource.remote

import com.theorydev.please_dont_boil_the_cat.core.network.call.safeCall
import com.theorydev.please_dont_boil_the_cat.data.bath.datasource.BathSource
import com.theorydev.please_dont_boil_the_cat.data.bath.datasource.remote.dto.BathDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.http.appendPathSegments
import kotlinx.serialization.json.Json

class RemoteBathSource(
    private val client: HttpClient,
    private val json: Json,
) : BathSource {
    override suspend fun getBaths() = safeCall<List<BathDto>>(json) {
        client.get {
            url {
                appendPathSegments("bath")
            }
        }
    }
}
