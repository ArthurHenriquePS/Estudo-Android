package com.example.minha_idade

import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.ui.unit.dp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.remember
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.minha_idade.ui.theme.MinhaIdadeTheme


// Aqui é o que será executado no aplicativo (celular)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MinhaIdadeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    MeuComponente()
                }
            }
        }
    }
}

// Conteúdo de desing do aplicativo
@Composable
fun MeuComponente(modifier: Modifier = Modifier) {

    var idade = remember {
        mutableStateOf(0)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Qual a sua idade?",
             fontSize = 24.sp,
             color = Color(0xFFAD1F4E),
             fontWeight = FontWeight.Bold
        )
        Text(text = "Precione os botões para infomar a sua idade",
             fontSize = 24.sp
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "${idade.value}",
             fontSize = 48.sp,
             fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(32.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = { idade.value-- },
                   modifier = Modifier.size(84.dp),
                   shape = RoundedCornerShape(8.dp),
                   colors = ButtonDefaults.buttonColors(Color(0xFFAD1F4E))
            ) {
                Text(text = "-",
                     fontSize = 48.sp
                )
            }
            Spacer(modifier = Modifier.width(32.dp))
            Button(onClick = { idade.value++},
                   modifier = Modifier.size(84.dp),
                   shape = RoundedCornerShape(8.dp),
                   colors = ButtonDefaults.buttonColors(Color(0xFFAD1F4E))){
                Text(text = "+",
                     fontSize = 48.sp
                )
            }
        }
    }
}

// Aqui é onde fica a interface do aplicativo (fora do celular)
@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun MeuComponentePreview() {
    MeuComponente()
}