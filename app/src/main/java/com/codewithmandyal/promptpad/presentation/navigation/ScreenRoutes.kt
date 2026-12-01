package com.codewithmandyal.promptpad.presentation.navigation

sealed class ScreenRoutes(val route : String) {
    object Splash : ScreenRoutes("splash")
    object Home : ScreenRoutes("home")
    object Chat : ScreenRoutes("chat")
    object TextGen : ScreenRoutes("textgen")
    object Image : ScreenRoutes("image")
    object Extract : ScreenRoutes("extract")
    object Settings : ScreenRoutes("settings")
}