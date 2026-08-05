package com.example.aty.jetpackcompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StateManageExp() {
    var score = remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        Text("Score ${score.intValue}", fontSize = 30.sp)
        Row(Modifier.fillMaxWidth()) {
            Button(
                onClick = { ++score.intValue },
                shape = CircleShape,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 10.dp)
            ) {
                Text("+", fontSize = 20.sp)
            }
            Button(
                onClick = { --score.intValue },
                shape = CircleShape,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 10.dp),
                enabled = score.intValue > 0
            ) {
                Text("-", fontSize = 20.sp)
            }

        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RememberSavableExp() {
    var score by rememberSaveable { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        Text("Score $score", fontSize = 30.sp)
        Row(Modifier.fillMaxWidth()) {
            Button(
                onClick = { ++score },
                shape = CircleShape,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 10.dp)
            ) {
                Text("+", fontSize = 20.sp)
            }
            Button(
                onClick = { --score },
                shape = CircleShape,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 10.dp),
                enabled = score > 0
            ) {
                Text("-", fontSize = 20.sp)
            }
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StateHostingParent() {
    var score by rememberSaveable { mutableStateOf(0) }
    CounterChild(score = score, increase = { ++score }, decrease = { --score })
}

@Composable
fun CounterChild(
    score: Int, increase: () -> Unit, decrease: () -> Unit
) {
    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        Text("Score $score", fontSize = 30.sp)
        Row(Modifier.fillMaxWidth()) {
            Button(
                onClick = { increase() },
                shape = CircleShape,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 10.dp)
            ) {
                Text("+", fontSize = 20.sp)
            }
            Button(
                onClick = { decrease() },
                shape = CircleShape,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 10.dp),
                enabled = score > 0
            ) {
                Text("-", fontSize = 20.sp)
            }
        }
    }
}