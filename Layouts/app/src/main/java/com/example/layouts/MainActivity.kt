package com.example.layouts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.layouts.ui.theme.LayoutsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LayoutsTheme {
                Surface(
                    // Usado para ocupar toda a tela
                    modifier = Modifier.size(width = 200.dp, height = 200.dp),
                    // Cor verde
                    color = Color.Green,
                    // Deixar a borda redonda
                    shape = RoundedCornerShape(topEnd = 32.dp, bottomStart = 32.dp),
                    // Acrescentar uma sombra
                    shadowElevation = 2.dp,
                    // Acrescentar uma borda
                    border = BorderStroke(width = 4.dp, color = Color.Cyan)
                       )
                    {
                        Box(
                            // Alinhamento do conteúdo
                            contentAlignment = Alignment.Center
                            ){

                            Button(
                                onClick = {/* TODO */},
                                // Modificador de posição de acordo com a tela (gráfico x e y)
                                //modifier = Modifier.offset(x = 20.dp, y = 30.dp)
                                // número negativo entre parênteses y = (-20).dp
                            ) {
                                Text(text = "Clique-me")
                            }
                            Text(
                                text = "Arthur",
                                // Modificador que faz uma posição diferente da Box
                                modifier = Modifier.align(Alignment.TopCenter)
                                )
                            }
                    }
                }
            }
        }
    }
