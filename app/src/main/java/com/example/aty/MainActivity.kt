package com.example.aty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.aty.jetpackcompose.ButtonExp
import com.example.aty.jetpackcompose.C10_navigation.NavGraph
import com.example.aty.jetpackcompose.OutlinedTextFieldExp
import com.example.aty.jetpackcompose.TestExample
import com.example.aty.jetpackcompose.TestExamplePreview
import com.example.aty.ui.theme.AtyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AtyTheme {
//                OutlinedTextFieldExp()
//                ButtonExp()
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