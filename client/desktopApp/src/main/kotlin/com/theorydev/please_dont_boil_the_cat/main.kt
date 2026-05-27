package com.theorydev.please_dont_boil_the_cat

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "PleaseDontBoilTheCat",
    ) {
        App()
    }
}