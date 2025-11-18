package nicolasmachado777.com.github.imc.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MenuScreen(
    onOpenImc: () -> Unit,
    onOpenTeam: () -> Unit,
    onLogout: () -> Unit
) {
    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Menu", style = MaterialTheme.typography.headlineMedium)

            Button(onClick = onOpenImc, modifier = Modifier.fillMaxWidth()) {
                Text("Cálculo de IMC")
            }
            Button(onClick = onOpenTeam, modifier = Modifier.fillMaxWidth()) {
                Text("Equipe")
            }
            Button(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
                Text("Voltar ao Login")
            }
        }
    }
}