package valenzuela.isabel.practica05_valenzuelaisabel.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import valenzuela.isabel.practica05_valenzuelaisabel.ui.screens.BolsaScreen
import valenzuela.isabel.practica05_valenzuelaisabel.ui.screens.CapturarScreen
import valenzuela.isabel.practica05_valenzuelaisabel.ui.screens.HomeScreen
import valenzuela.isabel.practica05_valenzuelaisabel.ui.screens.LoginScreen
import valenzuela.isabel.practica05_valenzuelaisabel.viewModel.AuthViewModel
import valenzuela.isabel.practica05_valenzuelaisabel.viewModel.PokemonViewModel

@Composable
fun AppNavigationController(
    authViewModel: AuthViewModel,
    pokemonViewModel: PokemonViewModel
) {
    val navController = rememberNavController();

    // estados
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()
    val username by authViewModel.username.collectAsState()

    // Efecto secundario
    // se ejecuta cada que cambie el valor del estado isLoggedIn
    // que hacer si esta loggeado
    LaunchedEffect(isLoggedIn) {
        if (isLoggedIn) {
            navController.navigate(Screen.Home.route)
        } else {
            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Login.route) {
                    // limpia toda la pila, luego navega a login y lo agrega a la pila
                    // para que no pueda regresar atrás si cierra sesión
                    inclusive = true
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) Screen.Home.route else Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(authViewModel)
        }

        composable(Screen.Home.route) {
            HomeScreen(
                username,
                {
                    authViewModel.logout()
                },
                {
                    navController.navigate(Screen.Bolsa.route)
                },
                {
                    navController.navigate(Screen.Capturar.route)
                }
            )
        }

        composable(Screen.Bolsa.route) {
            BolsaScreen(pokemonViewModel)
        }

        composable(Screen.Capturar.route) {
            CapturarScreen(pokemonViewModel, { navController.popBackStack() })
        }
    }
}

sealed class Screen(val route: String) {
    object Login: Screen("login")
    object Home: Screen("home")
    object Bolsa: Screen("bolsa")
    object Capturar: Screen("capturar")
}