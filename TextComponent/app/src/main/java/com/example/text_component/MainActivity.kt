package com.example.text_component

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.text_component.ui.theme.MontSerrat
import com.example.text_component.ui.theme.TextComponentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TextComponentTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting()
                }
            }
        }
    }
}

@Composable
fun Greeting() {
    Column(
        modifier = Modifier.padding(16.dp)
    ){
        Text(
            // Color(hexacimal) = Usado para colocar código hexadecimal e rgb
            modifier = Modifier
                .background(Color(0xFFAB1212))
                .border(border = BorderStroke(4.dp, color = Color.Blue))
                // Alinha a posição do texto na tela
                .align(Alignment.End)
                .fillMaxWidth(),
            text = "Estudando Programação Android",
            // Unidade de medida do texto = SP
            fontSize = 32.sp,
            color = Color.White,
            // Alinha a posição do texto no container do texto
            textAlign = TextAlign.Center,
            letterSpacing = 2.sp,
            // Para exportar uma fonte externa, crie uma pasta em res tipo fonte e coloque a fonte
            // Não deixe letras maiúsculas e Hiffén no nome da fonte
            // Crie uma variável no arquivo Type.ky
            // EX: val MontSerrat = FontFamily(Font(R.font.mont_serrat))
            // Coloque o nome da variável em fontFamily
            fontFamily = MontSerrat
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TextComponentTheme {
        Greeting()
    }
}