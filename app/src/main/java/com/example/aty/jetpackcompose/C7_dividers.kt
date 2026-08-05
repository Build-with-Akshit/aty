package com.example.aty.jetpackcompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HorizDivider() {
    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        Text("hello")
        HorizontalDivider(Modifier.padding(horizontal = 30.dp, vertical = 8.dp).width(199.dp), thickness = 5.dp, color = Color.Blue)
        Text("World")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VertcDivider() {
    Row(Modifier.fillMaxSize(),Arrangement.Center,Alignment.CenterVertically) {
        Text("hello")
        VerticalDivider(Modifier.padding(horizontal = 8.dp, vertical = 30.dp).height(50.dp), thickness = 5.dp, color = Color.Blue)
        Text("World")
    }
}