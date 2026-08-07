package com.example.aty.jetpackcompose.C10_navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class MyNavRoutes {
    //defined objects with sealed class inherited
    @Serializable
    object LoginScreen : MyNavRoutes()
    @Serializable
    object HomeScreen : MyNavRoutes()
    @Serializable
    data class WelcomeScreenUI(val userName: String) : MyNavRoutes()
}