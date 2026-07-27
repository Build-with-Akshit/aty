package com.example.aty.jetpackcompose

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//@Preview(showBackground = true, showSystemUi = false)
@Composable
fun TestExample() {
    Text(
        text = "Hello World welcome  2026 through",
        color = Color.Blue,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        letterSpacing = 3.sp,
        textAlign = TextAlign.Center,
        lineHeight = 24.sp
    )
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TestExamplePreview() {
    var name = remember { mutableStateOf("") }
    TextField(
        value = name.value,
        onValueChange = {
            name.value = it
        },
//        label = { Text(text = "Enter your name") },
        placeholder = { Text(text = "Enter your name") },
        leadingIcon = { Text(text = "8") },
        singleLine = true,
        shape = RoundedCornerShape(15.dp),
        colors = TextFieldDefaults.colors(
            unfocusedTextColor = Color.Yellow,
            focusedTextColor = Color.Blue,
            unfocusedContainerColor = Color.Red,
            focusedContainerColor = Color.Blue,
            focusedIndicatorColor = Color.Black,
            unfocusedIndicatorColor = Color.Transparent
        )

    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OutlinedTextFieldExp() {
    var name = remember { mutableStateOf("") }
    OutlinedTextField(
        value = name.value,
        onValueChange = {
            name.value = it
        },
        placeholder = { Text(text = "Enter Name") },
        leadingIcon = { Text(text = "*")},
        trailingIcon = { Text(text = "8")},
        singleLine = true,
        suffix = { Text(text = "@gmail.com") },
        shape = RoundedCornerShape(300.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color.Blue,
            unfocusedTextColor = Color.Black,
            unfocusedContainerColor = Color.Gray,
            focusedContainerColor = Color.Yellow,
            unfocusedBorderColor = Color.Blue,
            focusedBorderColor = Color.Black
        )
    )
}
