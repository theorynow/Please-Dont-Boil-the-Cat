package com.theorydev.please_dont_boil_the_cat.feature.bath.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.toRoute
import androidx.navigation.compose.composable
import com.theorydev.please_dont_boil_the_cat.app.navigation.AppDestination
import com.theorydev.please_dont_boil_the_cat.app.navigation.GlobalFeatureEntry
import com.theorydev.please_dont_boil_the_cat.feature.bath.ui.BathScreen
import kotlinx.serialization.Serializable

@Serializable
data class BathRoute(
    val bathId: String,
) : AppDestination

class BathEntryImpl : GlobalFeatureEntry {
    override fun registerGraph(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController,
    ) {
        navGraphBuilder.composable<BathRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<BathRoute>()
            BathScreen(bathId = route.bathId)
        }
    }
}
