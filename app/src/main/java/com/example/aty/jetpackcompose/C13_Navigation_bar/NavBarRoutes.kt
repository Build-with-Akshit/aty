package com.example.aty.jetpackcompose.C13_Navigation_bar

import kotlinx.serialization.Serializable

@Serializable
sealed class NavBarRoutes {
    @Serializable
    object HomeScreen : NavBarRoutes()
    @Serializable
    object SearchScreen : NavBarRoutes()
    @Serializable
    object NotificationScreen : NavBarRoutes()
    @Serializable
    object ProfileScreen : NavBarRoutes()

}