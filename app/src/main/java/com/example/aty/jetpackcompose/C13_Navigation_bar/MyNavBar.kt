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
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

//1. Entity Data Class & Routes Define Karna
data class NavItem(var title: String, var icon: ImageVector, val route: NavBarRoutes)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyNavBar(navCont: NavHostController, key: String) {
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

    //2. Create the List of Items
    val navItems = listOf(
        NavItem("Home", Icons.Default.Home, NavBarRoutes.HomeScreen),
        NavItem("Search", Icons.Default.Search, NavBarRoutes.SearchScreen),
        NavItem("Notification", Icons.Default.Notifications, NavBarRoutes.NotificationScreen),
        NavItem("Profile", Icons.Default.Person, NavBarRoutes.ProfileScreen)
    )

    //3. NavigationBar & Iteration (UI)
    NavigationBar() {
        navItems.forEach {
            NavigationBarItem(
                selected = it.title == key, // Selection match karne ka logic
                onClick = {
                    navCont.navigate(it.route) {  // BackStack handle karne ka code yahan aayega (Dekhiye next section)
                        // Clear BackStack to Start Destination -> Back press par user seedha start destination (Home) par aayega. Beech ki naviagted screens skip ho jayengi.
                        popUpTo(navCont.graph.startDestinationId) {
                            saveState = true
                        }
                        // Prevent Multiple Instances
                        launchSingleTop = true   //Agar user Home par hai aur baar-baar Home click kare, toh multiple Home screens stack me add NAHI hongi.
                        // Restore the saved state
                        restoreState = true    //Jab user wapas tab par aayega, tab state (scroll vagairah) restore ho jayegi.
                    } },
                icon = { Icon(it.icon, it.title) },
                label = { Text(it.title) },
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Blue,
                    selectedTextColor = Color.Green,
                    indicatorColor = Color.Yellow,
                    unselectedIconColor = Color.White,
                    unselectedTextColor = Color.Yellow,
                    disabledIconColor = Color.Red,
                    disabledTextColor = Color.Magenta
                )
            )
        }
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.MoreVert, "More") },
            label = { Text("More") }
        )
    }
}
