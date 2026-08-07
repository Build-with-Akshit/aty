package com.example.aty.jetpackcompose.C10_navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun NavGraph() {
    //controller used for navigation
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = MyNavRoutes.LoginScreen


    ) {
        composable<MyNavRoutes.LoginScreen> {
            LoginScreenUI(navController)
        }
        composable<MyNavRoutes.HomeScreen> {
            HomeScreenUI(navController)
        }
        composable<MyNavRoutes.WelcomeScreenUI> { backStkEntry ->
            val data = backStkEntry.toRoute<MyNavRoutes.WelcomeScreenUI>()
            WelcomeScreenUI(navController, data.userName)
        }
    }
}