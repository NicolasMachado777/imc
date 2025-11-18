package nicolasmachado777.com.github.imc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import nicolasmachado777.com.github.imc.navigation.Route
import nicolasmachado777.com.github.imc.ui.screens.ImcScreen
import nicolasmachado777.com.github.imc.ui.screens.LoginScreen
import nicolasmachado777.com.github.imc.ui.screens.MenuScreen
import nicolasmachado777.com.github.imc.ui.screens.TeamScreen
import nicolasmachado777.com.github.imc.ui.theme.GS2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GS2Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    GS2AppRoot()
                }
            }
        }
    }
}

@Composable
fun GS2AppRoot() {

    var current by rememberSaveable { mutableStateOf(Route.Login.name) }

    when (Route.valueOf(current)) {
        Route.Login -> LoginScreen(
            onLoginOk = { current = Route.Menu.name }
        )

        Route.Menu -> MenuScreen(
            onOpenImc = { current = Route.Imc.name },
            onOpenTeam = { current = Route.Team.name },
            onLogout = { current = Route.Login.name }
        )

        Route.Imc -> ImcScreen(
            onBack = { current = Route.Menu.name }
        )

        Route.Team -> TeamScreen(
            onBack = { current = Route.Menu.name }
        )
    }
}