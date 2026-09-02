package com.example.aty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.aty.jetpackcompose.C13_Navigation_bar.NavGraph
import com.example.aty.ui.theme.AtyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AtyTheme {
//                OutlinedTextFieldExp()
//                ButtonExp()
//                com.example.aty.jetpackcompose.C13_Navigation_bar.NavGraph()
                NavGraph()
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
            }
        }
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
////@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun GreetingPreview() {
//    AtyTheme {
//        Greeting("Android")
//    }
//}