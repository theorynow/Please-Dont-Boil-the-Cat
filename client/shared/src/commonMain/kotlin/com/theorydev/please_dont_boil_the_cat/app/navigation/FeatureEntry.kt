package com.theorydev.please_dont_boil_the_cat.app.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController

interface FeatureEntry {
    fun registerGraph(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController,
    )
}

interface GlobalFeatureEntry : FeatureEntry
