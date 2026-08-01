package com.example.aty.jetpackcompose

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.AbsoluteCutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ButtonExp() {
    var context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { Toast.makeText(context, "Button Clicked!", Toast.LENGTH_SHORT).show() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(50.dp),
            shape = AbsoluteCutCornerShape(10.dp),
//            colors = ButtonColors(contentColor = Color.Yellow, containerColor = Color.Black, disabledContentColor = Color.White, disabledContainerColor = Color.Blue),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.Yellow, containerColor = Color.Black
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 20.dp,
                focusedElevation = 40.dp,
                pressedElevation = 100.dp,
                hoveredElevation = 130.dp
            ),
            border = BorderStroke(width = 2.dp, color = Color.Blue)

        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 22.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Click me")
                Spacer(modifier = Modifier.width(15.dp))
                Text(text = "Click Me")
            }
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreen() {
    val context = LocalContext.current
    var name = remember { mutableStateOf("") }
    var email = remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(140.dp)
                .background(color = Color.LightGray, shape = RoundedCornerShape(3.dp))
                .padding(vertical = 7.dp)
        ) {
            Text(
                text = "Login Here",
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = name.value,
            onValueChange = { name.value = it },
            label = { Text("Name") },
            shape = RoundedCornerShape(10.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        TextField(
            value = email.value,
            onValueChange = { email.value = it },
            label = { Text("Email") },
            shape = RoundedCornerShape(10.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Button(
            onClick = {
                Toast.makeText(context, "Logging in ${name.value}", Toast.LENGTH_SHORT).show()
            },
            shape = RoundedCornerShape(10.dp),
            enabled = name.value.isNotEmpty() && email.value.isNotEmpty()
        ) {
            Text(text = "Login")
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OutlinedButtonExp() {
    var context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedButton(
            onClick = { Toast.makeText(context, "Processing...", Toast.LENGTH_LONG).show() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(2.dp, Color.Red),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.Red, containerColor = Color.Yellow
            )
        ) {
            Text(text = "Outlined Button")
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TextButtonExp() {
    var context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextButton(
            onClick = { Toast.makeText(context, "texting...", Toast.LENGTH_SHORT).show() },
        ) { Text("Text Button") }
        Text(text = "Clickable text", modifier = Modifier.clickable(onClick = {}))
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun IconButtonExp() {
    var context = LocalContext.current
    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            IconButton(onClick = { Toast.makeText(context, "Icon Button Clicked...", Toast.LENGTH_SHORT).show()}) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = "refresh icon button")
            }
            IconButton(onClick = { Toast.makeText(context, "Icon Button Clicked...", Toast.LENGTH_SHORT).show()}) {
                Icon(imageVector = Icons.Default.Close, contentDescription = "close icon button")
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Icon(imageVector = Icons.Default.Refresh, contentDescription = "refresh icon", modifier = Modifier.clickable(onClick = {}))
            Icon(imageVector = Icons.Default.Close, contentDescription = "close icon", modifier = Modifier.clickable(onClick = {}))
        }
    }
}