package com.example.ca_1assigment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SimpleGrid()
        }
    }
}

@Composable
fun SimpleGrid() {

    var isOn by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row {
            Button(onClick = { isOn = !isOn }) {
                Text(if (isOn) "On" else "Off")
            }
            Button(onClick = {}) { Text("2") }
            Button(onClick = {}) { Text("3") }
        }

        Row {
            Button(onClick = {}) { Text("4") }
            Button(onClick = {}) { Text("5") }
            Button(onClick = {}) { Text("6") }
        }

        Row {
            Button(onClick = {}) { Text("7") }
            Button(onClick = {}) { Text("8") }
            Button(onClick = {}) { Text("9") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSimpleGrid() {
    SimpleGrid()
}
