package com.example.aty.jetpackcompose.C12_scaffold

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun TopBar() {
    TopAppBar(
        title = { Text("Kaddu ka App", fontWeight = FontWeight.SemiBold) },
        navigationIcon = {
            IconButton(onClick = {}) {
                Icon(imageVector = Icons.Default.Menu, contentDescription = "menu")
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Search, "search")
            }
            IconButton(onClick = {}) {
                Icon(Icons.Default.MoreVert, "MoreVert")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(titleContentColor = Color.White, containerColor = Color.Blue, actionIconContentColor = Color.White, navigationIconContentColor = Color.White)
    )
}