package com.smsbusapp.ui

sealed class AppScreen {
    data object Home : AppScreen()
    data class Info(val page: InfoPageType) : AppScreen()
}

enum class InfoPageType {
    LEGAL,
    PRIVACY,
    ABOUT,
    FAQ
}
