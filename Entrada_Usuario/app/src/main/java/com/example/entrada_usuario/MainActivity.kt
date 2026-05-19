package com.example.entrada_usuario

import android.os.Bundle
import android.widget.NumberPicker
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.entrada_usuario.ui.theme.Entrada_UsuarioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Entrada_UsuarioTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                )
                {
                    Greeting()
                }

            }
        }
    }
}

@Composable
fun Greeting() {
    Column(
        modifier = Modifier
            .padding(32.dp)
    ) {
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = "",
            onValueChange = {},
            // Recurso que deixa a linha coloca texto na caixa de digitação de texto
            // Ele vai para a parte de cima
            label = {
                Text(text = "Digite o seu nome")
            },
            // Igual no HTML
            placeholder = {
                Text(text = "Nome")
            },
            trailingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.settings),
                    contentDescription = "Icone de configuração"
                )
            },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.person_24),
                    contentDescription = "Icone de um usuário"
                )
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Entrada_UsuarioTheme {
        Greeting()
    }
}