package com.aulasandroid.componenteestado2

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.aulasandroid.componenteestado2.ui.theme.ComponenteEstado2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponenteEstado2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComponenteEstadoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun ComponenteEstadoScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        val nome = remember{
            mutableStateOf("") }

        val idade = remember {
            mutableStateOf( "") }

        TextField(
            value = nome.value,
            onValueChange = { novoValor ->
                //Log.i("teste", novoValor)

                nome.value = novoValor
            },
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
            label = {
                Text(text = "Nome e sobrenome")
            },
            placeholder = {
                Text(text = "Digite seu nome:")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "icone pessoa",
                    tint = Color(180,100,120)
                )
            }
        )

        TextField(
            value = idade.value,
            onValueChange = { novoValor ->
                //Log.i("teste", novoValor)
                idade.value = novoValor
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = {
                Text(text = "idade")
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Face,
                    contentDescription = "icone pessoa",
                    tint = Color(180, 100 ,120)
                )
            }
        )

    }
}