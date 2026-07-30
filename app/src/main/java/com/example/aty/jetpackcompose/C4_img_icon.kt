package com.example.aty.jetpackcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aty.R

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ImageExp() {
    Image(
        painter = painterResource(R.drawable.back),
        contentDescription = "Silicon Valley",
        modifier = Modifier
            .padding(30.dp)
            .size(300.dp, 120.dp)
            .clip(shape = CircleShape),
        contentScale = ContentScale.Crop
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun IconExp() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
    Icon(
        imageVector = Icons.Default.Build,
        contentDescription = "Build-with-Akshit",
        modifier = Modifier.size(50.dp),
        tint = Color.Magenta
    )
    }
}
