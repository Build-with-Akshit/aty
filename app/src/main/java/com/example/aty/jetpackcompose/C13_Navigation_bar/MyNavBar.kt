package com.example.aty.jetpackcompose.C13_Navigation_bar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

data class NavItem(var title: String, var icon: ImageVector, val route : NavBarRoutes)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyNavBar(navCont: NavHostController) {
    /*
        BottomAppBar() {
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceAround) {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Home, "home")
                }
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Search, "search")
                }
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Notifications, "notification")
                }
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Person, "profile")
                }
            }
        }
    */

    /*

        NavigationBar(containerColor = Color.Blue) {
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceAround) {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Home, "home")
                }
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Search, "search")
                }
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Notifications, "notification")
                }
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Person, "profile")
                }
            }
        }
    */

    val navItems = listOf(
        NavItem("Howe", Icons.Default.Home, NavBarRoutes.HomeScreen),
        NavItem("Search", Icons.Default.Search, NavBarRoutes.SearchScreen),
        NavItem("Notification", Icons.Default.Notifications, NavBarRoutes.NotificationScreen),
        NavItem("Profile", Icons.Default.Person, NavBarRoutes.ProfileScreen)
    )

    NavigationBar() {
        navItems.forEach {
            NavigationBarItem(
                selected = false,
                onClick = { navCont.navigate(it.route) },
                icon = { Icon(it.icon, it.title) },
                label = { Text(it.title) })
        }
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.MoreVert, "More") },
            label = { Text("More") }
        )
    }
}
