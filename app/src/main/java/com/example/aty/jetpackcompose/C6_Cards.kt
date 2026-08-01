package com.example.aty.jetpackcompose

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fitInside
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CardExp() {
    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
//            colors = CardDefaults.cardColors(Color(0xFFE3F2FD)),
            colors = CardDefaults.cardColors(Color.Red.copy(alpha = .45f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 20.dp),
            border = BorderStroke(2.dp, Color.Blue)
        ) {
            Text(
                text = "This is a card.", fontSize = 30.sp, modifier = Modifier.padding(20.dp)
            )
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NeedRootCard() {
    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        Arrangement.Center,
        Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
//                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
//                horizontalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier
                    .fillMaxHeight()
                    .width(10.dp))
                Column (Modifier.fillMaxHeight(), Arrangement.Center) {
                Box(modifier = Modifier.size(90.dp).background(color = Color.LightGray, shape = CircleShape), contentAlignment = Alignment.Center,) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Neat Root profile",
                        modifier = Modifier.size(60.dp),
                        tint = Color.Gray
                    )

                }

                }
                Spacer(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(10.dp)
                )
                Column(modifier = Modifier.fillMaxHeight(),Arrangement.Center) {
//                    Spacer(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .height(10.dp)
//                    )
                    Text(text = "Neet Roots", fontWeight = FontWeight.ExtraBold, fontSize = 30.sp)
                    Spacer(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                    )
                    Text(
                        text = "The most subscribed YouTube", fontSize = 16.sp, maxLines = 1
                    )
                    Text(text = "channel for Android Development", fontSize = 16.sp, maxLines = 1)
                }
                Spacer(modifier = Modifier
                    .fillMaxHeight()
                    .width(10.dp))

            }
        }
    }
}