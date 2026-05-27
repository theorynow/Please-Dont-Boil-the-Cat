package com.theorydev.please_dont_boil_the_cat

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform