package com.theorydev.please_dont_boil_the_cat.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: AppDestination,
    featureEntries: List<FeatureEntry>,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
        builder = {
            featureEntries.forEach { entry ->
                entry.registerGraph(this, navController)
            }
        },
    )
}
