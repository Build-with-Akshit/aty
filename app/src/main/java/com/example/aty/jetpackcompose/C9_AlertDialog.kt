package com.example.aty.jetpackcompose

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AlertDialogExp() {
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var context = LocalContext.current
    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        Card(
            Modifier
                .fillMaxWidth()
                .padding(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 16.dp)
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                Arrangement.SpaceAround,
                Alignment.CenterVertically
            ) {
                Text(
                    "Alert Dilog ",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.DarkGray
                )
                IconButton(
                    onClick = { showDialog = true },
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color.DarkGray)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "delete Err",
                        tint = Color.LightGray
                    )
                }
            }
        }
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
//                confirmButton = { TextButton(onClick = {showDialog=false}, content = "confirm") },
                confirmButton = {
                    Button(
                        onClick = {
                            Toast.makeText(context, "Item Deleted Successfully", Toast.LENGTH_SHORT)
                                .show()
                            showDialog = false
                        }, colors = ButtonDefaults.buttonColors(
                            containerColor = Color.DarkGray, contentColor = Color.White
                        )
                    ) { Text("Confirm") }
                },
                dismissButton = {
                    Button(
                        onClick = {
                            showDialog = false
                        }, colors = ButtonDefaults.buttonColors(
                            containerColor = Color.LightGray, contentColor = Color.DarkGray
                        )
                    ) { Text("Cancel") }
                },
                icon = { Icon(Icons.Default.Delete, contentDescription = "Delete") },
                title = { Text("Delete Item") },
                text = { Text("Are you sure you want to delete this item?") },
                containerColor = Color.White,
                iconContentColor = Color.Red,
                titleContentColor = Color.DarkGray,
                textContentColor = Color.DarkGray,
                tonalElevation = 20.dp
            )
        }
    }
}