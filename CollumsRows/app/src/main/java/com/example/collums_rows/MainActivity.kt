package com.example.collums_rows

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.collums_rows.ui.theme.CollumsRowsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CollumsRowsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) { 
                    LayoutScreen()
                }
            }
        }
    }
}

@Composable
fun LayoutScreen() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { /* TODO */}) {
            Text(text = "Botão 1")
        }
        Button(onClick = { /* TODO */}) {
            Text(text = "Botão 2")
        }
        Button(onClick = { /* TODO */}) {
            Text(text = "Botão 3")
        }
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .background(Color.Blue)
                .fillMaxHeight()
        ) {
            Text(text = "Arthur")
            Text(text = "Android")
            Text(text = "Android Studio")
            Row(
                verticalAlignment = Alignment.Bottom,
                modifier = Modifier
                    .height(200.dp)
                    .background(Color.Gray)
                    .fillMaxWidth()
            ) {
                Button(onClick = {/* TODO */}) {
                    Text(text = "Botão 4")
                }
                Button(onClick = {/* TODO */}) {
                    Text(text = "Botão 5")
                }
                Button(onClick = {/* TODO */}) {
                    Text(text = "Botão 5")
                }
                Column() {
                    Button(onClick = {/* TODO */}) {
                        Text(text = "Botão 6")
                    }
                    Button(onClick = {/* TODO */}) {
                        Text(text = "Botão 7")
                    }
                    Button(onClick = {/* TODO */}) {
                        Text(text = "Botão 8")
                    }
                    Button(onClick = {/* TODO */}) {
                        Text(text = "Botão 9")
                    }
                }
            }
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .background(Color.Magenta)
                    .fillMaxSize()
                ) {
                Button(onClick = {/* TODO */}) {
                    Text(text = "Botão 10")
                }
                Button(onClick = {/* TODO */}) {
                    Text(text = "Botão 11")
                }
                Button(onClick = {/* TODO */}) {
                    Text(text = "Botão 12")
                }
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun LayoutScreenPreview() {
    LayoutScreen()
}