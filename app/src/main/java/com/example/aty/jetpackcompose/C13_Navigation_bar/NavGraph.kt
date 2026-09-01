package com.example.aty.jetpackcompose.C13_Navigation_bar

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraph() {
    val navCont = rememberNavController()
    NavHost(navController = navCont, startDestination = NavBarRoutes.HomeScreen) {
        composable<NavBarRoutes.HomeScreen>{
            NavBarHomeScreen(navCont)
        }
        composable<NavBarRoutes.SearchScreen>{
            NavBarSearchScreen(navCont)
        }
        composable<NavBarRoutes.NotificationScreen>{
            NavBarNotificationScreen(navCont)
        }
        composable<NavBarRoutes.ProfileScreen>{
            NavBarProfileScreen(navCont)
        }
    }
    
}