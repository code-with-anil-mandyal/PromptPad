package com.codewithmandyal.promptpad.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.codewithmandyal.promptpad.presentation.screens.chat.ChatScreen
import com.codewithmandyal.promptpad.presentation.screens.home.HomeScreen
import com.codewithmandyal.promptpad.presentation.screens.splash.SplashScreen
import com.codewithmandyal.promptpad.presentation.screens.textGeneration.TextGenerationScreen

@Composable
fun AppNavigation(modifier: Modifier) {

    val navController = rememberNavController()

    val splash = ScreenRoutes.Splash.route

    NavHost(
        navController = navController,
        startDestination = splash,
        modifier = modifier
    ){
        composable(splash){
            SplashScreen(
                onSplashComplete = {
                    navController.navigate(ScreenRoutes.Home.route){
                        popUpTo(ScreenRoutes.Splash.route){
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(ScreenRoutes.Home.route){
            HomeScreen(
                openTextGeneration = {
                    navController.navigate(ScreenRoutes.TextGen.route)
                },
                openChat = {
                    navController.navigate(ScreenRoutes.Chat.route)
                }

            )
        }

        composable(ScreenRoutes.TextGen.route){
            TextGenerationScreen(
                onBackPress = {
                    navController.popBackStack()
                }
            )
        }

        composable(ScreenRoutes.Chat.route){
            ChatScreen(
                onBackPress = {
                    navController.popBackStack()

                }
            )
        }

    }
}