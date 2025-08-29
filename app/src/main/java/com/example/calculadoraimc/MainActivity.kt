package com.example.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle

import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraIMCTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculadoraIMCScreen()
                }
            }
        }
    }
}

@Composable
fun CalculadoraIMCScreen() {
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var corResultado by remember { mutableStateOf(Color.Unspecified) }
    var corFundo by remember { mutableStateOf(Color.Transparent) }
    var icone by remember { mutableStateOf(Icons.Filled.Info) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Calculadora de IMC",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (cm ou m)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Text(
            text = "Exemplo: 1.75 (metros) ou 175 (centímetros)",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(top = 4.dp, bottom = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val pesoFloat = peso.replace(",", ".").toFloatOrNull()
                val alturaFloat = altura.replace(",", ".").toFloatOrNull()

                if (pesoFloat != null && alturaFloat != null && alturaFloat > 0) {
                    val alturaMetros = if (alturaFloat > 3) alturaFloat / 100 else alturaFloat
                    val imc = pesoFloat / (alturaMetros * alturaMetros)
                    val classificacao = classificarIMC(imc)

                    resultado = "Seu IMC: %.2f\n%s".format(imc, classificacao)
                    corResultado = corPorClassificacao(classificacao)
                    corFundo = fundoPorClassificacao(classificacao)
                    icone = iconePorClassificacao(classificacao)

                } else {
                    resultado = "Insira valores válidos de peso e altura!"
                    corResultado = Color.Red
                    corFundo = Color(0xFFFFCDD2)

                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular IMC")
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (resultado.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = corFundo),
                shape = MaterialTheme.shapes.medium,
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = icone,
                        contentDescription = null,
                        tint = corResultado,
                        modifier = Modifier.size(40.dp).padding(end = 12.dp)
                    )
                    Text(
                        text = resultado,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = corResultado
                    )
                }
            }
        }
    }
}

private fun classificarIMC(imc: Float): String {
    return when {
        imc < 18.5 -> "Abaixo do peso"
        imc < 24.9 -> "Peso normal"
        imc < 29.9 -> "Sobrepeso"
        imc < 34.9 -> "Obesidade Grau I"
        imc < 39.9 -> "Obesidade Grau II"
        else -> "Obesidade Grau III"
    }
}

private fun corPorClassificacao(classificacao: String): Color {
    return when (classificacao) {
        "Abaixo do peso" -> Color.Blue
        "Peso normal" -> Color(0xFF2E7D32)
        "Sobrepeso" -> Color(0xFFFF9800)
        "Obesidade Grau I",
        "Obesidade Grau II",
        "Obesidade Grau III" -> Color.Red
        else -> Color.Unspecified
    }
}

private fun fundoPorClassificacao(classificacao: String): Color {
    return when (classificacao) {
        "Abaixo do peso" -> Color(0xFFBBDEFB)
        "Peso normal" -> Color(0xFFC8E6C9)
        "Sobrepeso" -> Color(0xFFFFE0B2)
        "Obesidade Grau I",
        "Obesidade Grau II",
        "Obesidade Grau III" -> Color(0xFFFFCDD2)
        else -> Color.Transparent
    }
}

private fun iconePorClassificacao(classificacao: String) = when (classificacao) {
    "Abaixo do peso" -> Icons.Filled.Info
    "Peso normal" -> Icons.Filled.CheckCircle
    "Sobrepeso" -> Icons.Filled.Warning
    "Obesidade Grau I",
    "Obesidade Grau II",
    "Obesidade Grau III" -> Icons.Filled.Info
    else -> Icons.Filled.Info
}

@Preview(showBackground = true)
@Composable
fun PreviewCalculadoraIMC() {
    CalculadoraIMCTheme {
        CalculadoraIMCScreen()
    }
}