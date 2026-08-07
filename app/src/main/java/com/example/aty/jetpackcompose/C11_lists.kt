package com.example.aty.jetpackcompose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LazyCloumnExp() {
    LazyColumn(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(count = 50) {
            Text(
                "Str $it",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .background(color = Color.DarkGray)
                    .padding(4.dp)
            )
            Spacer(Modifier.height(4.dp))
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LazyRowExp() {
    LazyRow(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(count = 12) {
            Text(
                "R$it", fontSize = 24.sp,
                fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier
                    .background(color = Color.DarkGray)
                    .padding(8.dp)
            )
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NestedLazyList() {
    LazyColumn(
        Modifier
            .fillMaxSize()
            .padding(top = 90.dp, start = 20.dp, end = 20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(10) {
            Text(
                "Row $it", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier
                    .background(color = Color(0xFFFFC0CB), shape = RoundedCornerShape(10.dp))
                    .padding(8.dp)
            )
            Spacer(Modifier.height(16.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(20) {
                    Box(
                        Modifier
                            .size(110.dp)
                            .background(color = Color.LightGray, shape = RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "R$it",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.Black
                        )
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TypesOfItemsFun() {
    Row(
        Modifier
            .fillMaxSize()
            .padding(top = 30.dp, start = 16.dp, end = 16.dp)
    ) {

        LazyRow(
            Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(30.dp)
        ) {
            //01 - item { }
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("01 - item { }",
                        modifier = Modifier
                            .padding(bottom = 20.dp)
                            .background(color = Color.LightGray, shape = RoundedCornerShape(20.dp))
                            .padding(horizontal = 16.dp, vertical = 5.dp)
                    )
                    LazyColumn() {
                        item { Text("item{ }") }
                    }
                }
            }

            //02 - items() {  }
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("02 - items() {  }",
                        modifier = Modifier
                            .padding(bottom = 20.dp)
                            .background(color = Color.LightGray, shape = RoundedCornerShape(20.dp))
                            .padding(horizontal = 16.dp, vertical = 5.dp)
                    )
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(28.dp)) {
                        items(20) {
                            Text("items index: $it")
                        }
                    }
                }
            }
            //03 - items(list) {  }
            val names = listOf<String>("apple", "banana", "cat", "dog")
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("03 - items(list) {  }",
                        modifier = Modifier
                            .padding(bottom = 20.dp)
                            .background(color = Color.LightGray, shape = RoundedCornerShape(20.dp))
                            .padding(horizontal = 16.dp, vertical = 5.dp)
                    )
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(28.dp)) {
                        items(names) {
                            Text("Element : $it")
                        }
                    }
                }
            }
            //04 - itemsIndexed(list)
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("04 - itemsIndexed(list)",
                        modifier = Modifier
                            .padding(bottom = 20.dp)
                            .background(color = Color.LightGray, shape = RoundedCornerShape(20.dp))
                            .padding(horizontal = 16.dp, vertical = 5.dp)
                    )
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(28.dp)) {
                        itemsIndexed(names) { index, name ->
                            Text("Element-$index : $name")

                        }
                    }
                }
            }
        }
    }
}