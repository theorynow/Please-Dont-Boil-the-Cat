package com.theorydev.please_dont_boil_the_cat

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.theorydev.please_dont_boil_the_cat.app.di.appModules
import com.theorydev.please_dont_boil_the_cat.app.navigation.AppNavHost
import com.theorydev.please_dont_boil_the_cat.app.navigation.GlobalFeatureEntry
import com.theorydev.please_dont_boil_the_cat.feature.menu.navigation.MenuRoute
import org.koin.compose.KoinApplication
import org.koin.compose.getKoin

@Composable
@Preview
fun App() {
    KoinApplication(
        application = {
            modules(appModules)
        },
    ) {
        MaterialTheme {
            AppContent()
        }
    }
}

@Composable
private fun AppContent() {
    val navController = rememberNavController()
    val koin = getKoin()
    val globalFeatures = remember(koin) {
        koin.getAll<GlobalFeatureEntry>()
    }

    AppNavHost(
        navController = navController,
        startDestination = MenuRoute,
        featureEntries = globalFeatures,
        modifier = Modifier.fillMaxSize(),
    )
}
