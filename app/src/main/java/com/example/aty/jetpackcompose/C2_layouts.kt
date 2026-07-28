package com.example.aty.jetpackcompose

import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.modifier.modifierLocalProvider
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RowExp() {
    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "apple", fontSize = 30.sp)
        Text(text = "banana", fontSize = 30.sp)
        Text(text = "cucumber", fontSize = 30.sp)
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ColumnExp() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val name = remember { mutableStateOf("") }
        val email = remember { mutableStateOf("") }
        Text(text = "Login Here")
        OutlinedTextField(
            value = name.value,
            onValueChange = { name.value = it },
            placeholder = { Text(text = "Name") }
        )
        OutlinedTextField(
            value = email.value,
            onValueChange = { email.value = it },
            placeholder = { Text("Email") })
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BoxLayoutExp() {
    Box(
        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
    ){
        Text(text = "TopEnd", modifier = Modifier.align(Alignment.TopEnd), fontSize = 30.sp)
        Text(text = "Centre", modifier = Modifier.align(Alignment.Center), fontSize = 30.sp)
        Text(text = "BottomStart", modifier = Modifier.align(Alignment.BottomStart), fontSize = 30.sp)
    }
}



//    Box(modifier = Modifier.fillMaxSize()) {
//        Text(
//            text = "Top Start",
//            modifier = Modifier.align(Alignment.TopStart)
//        )
//        Text(
//            text = "Center",
//            modifier = Modifier.align(Alignment.Center)
//        )
//        Text(
//            text = "Bottom End",
//            modifier = Modifier.align(Alignment.BottomEnd)
//        )
//    }
