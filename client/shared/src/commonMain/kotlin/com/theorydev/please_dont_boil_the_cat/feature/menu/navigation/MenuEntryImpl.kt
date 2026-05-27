package com.theorydev.please_dont_boil_the_cat.feature.menu.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.theorydev.please_dont_boil_the_cat.app.navigation.AppDestination
import com.theorydev.please_dont_boil_the_cat.app.navigation.GlobalFeatureEntry
import com.theorydev.please_dont_boil_the_cat.feature.bath.navigation.BathRoute
import com.theorydev.please_dont_boil_the_cat.feature.menu.ui.MenuScreen
import kotlinx.serialization.Serializable

@Serializable
data object MenuRoute : AppDestination

class MenuEntryImpl : GlobalFeatureEntry {
    override fun registerGraph(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController,
    ) {
        navGraphBuilder.composable<MenuRoute> {
            MenuScreen(
                onPublicBathroomClick = {
                    navController.navigate(BathRoute(bathId = PUBLIC_BATHROOM_ID))
                },
                onPrivateBathroomClick = {
                    navController.navigate(BathRoute(bathId = PRIVATE_BATHROOM_ID))
                },
            )
        }
    }

    private companion object {
        const val PUBLIC_BATHROOM_ID = "public"
        const val PRIVATE_BATHROOM_ID = "private"
    }
}
