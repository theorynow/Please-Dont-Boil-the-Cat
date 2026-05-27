package com.theorydev.please_dont_boil_the_cat.data.menu.datasource.remote

import com.theorydev.please_dont_boil_the_cat.core.network.call.safeCall
import com.theorydev.please_dont_boil_the_cat.data.menu.datasource.MenuSource
import com.theorydev.please_dont_boil_the_cat.data.menu.datasource.remote.dto.MenuItemDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.http.appendPathSegments
import kotlinx.serialization.json.Json

class RemoteMenuSource(
    private val client: HttpClient,
    private val json: Json,
) : MenuSource {
    override suspend fun getMenu() = safeCall<List<MenuItemDto>>(json) {
        client.get {
            url {
                appendPathSegments("menu")
            }
        }
    }
}
