package nicolasmachado777.com.github.imc.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.text.DecimalFormat
import kotlin.math.pow

@Composable
fun ImcScreen(
    onBack: () -> Unit
) {
    var nome by rememberSaveable { mutableStateOf("") }
    var pesoTxt by rememberSaveable { mutableStateOf("") }
    var alturaTxt by rememberSaveable { mutableStateOf("") }

    var resultado by rememberSaveable { mutableStateOf<String?>(null) }
    var classificacao by rememberSaveable { mutableStateOf<String?>(null) }
    var erro by rememberSaveable { mutableStateOf<String?>(null) }

    fun sanitize(input: String): String {
        return input.trim()
            .replace(" ", "")
            .replace(",", ".")
    }

    fun parseDouble(input: String): Double? {
        if (input.isBlank()) return null
        return sanitize(input).toDoubleOrNull()
    }

    fun classificar(imc: Double): String {
        return when {
            imc < 18.5 -> "Abaixo do peso"
            imc < 25.0 -> "Peso normal"
            imc < 30.0 -> "Sobrepeso"
            imc < 35.0 -> "Obesidade I"
            imc < 40.0 -> "Obesidade II"
            else -> "Obesidade III"
        }
    }

    fun calcular() {
        erro = null
        resultado = null
        classificacao = null

        val peso = parseDouble(pesoTxt)
        var altura = parseDouble(alturaTxt)

        if (nome.isBlank()) {
            erro = "Informe seu nome."
            return
        }
        if (peso == null || peso <= 0.0) {
            erro = "Peso inválido. Use valores maiores que 0 (ex.: 70,5)."
            return
        }
        if (altura == null || altura <= 0.0) {
            erro = "Altura inválida. Use metros (ex.: 1,70) ou cm (ex.: 170)."
            return
        }

        if (altura > 10.0) {
            altura = altura / 100.0
        }

        if (altura <= 0.0) {
            erro = "Altura inválida após conversão."
            return
        }

        val imc = peso / altura.pow(2.0)
        val df = DecimalFormat("#0.00")
        resultado = "$nome, seu IMC é ${df.format(imc)}"
        classificacao = classificar(imc)
    }

    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Calculadora de IMC", style = MaterialTheme.typography.headlineMedium)

            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Seu nome") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = pesoTxt,
                onValueChange = { pesoTxt = it },
                label = { Text("Peso (kg)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                placeholder = { Text("Ex.: 70,5") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = alturaTxt,
                onValueChange = { alturaTxt = it },
                label = { Text("Altura (m ou cm)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                placeholder = { Text("Ex.: 1,70 ou 170") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(onClick = { calcular() }, modifier = Modifier.fillMaxWidth()) {
                Text("Calcular")
            }

            if (resultado != null) {
                Text(resultado!!, style = MaterialTheme.typography.titleMedium)
            }
            if (classificacao != null) {
                Text("Classificação: $classificacao", style = MaterialTheme.typography.bodyLarge)
            }
            if (erro != null) {
                Text(erro!!, color = MaterialTheme.colorScheme.error)
            }

            Spacer(Modifier.height(8.dp))
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Voltar")
            }
        }
    }
}