package valenzuela.isabel.practica05_valenzuelaisabel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import valenzuela.isabel.practica05_valenzuelaisabel.data.DataStoreManager
import valenzuela.isabel.practica05_valenzuelaisabel.data.PokemonDatabase
import valenzuela.isabel.practica05_valenzuelaisabel.data.PokemonRepository
import valenzuela.isabel.practica05_valenzuelaisabel.navigation.AppNavigationController
import valenzuela.isabel.practica05_valenzuelaisabel.ui.theme.Practica05_ValenzuelaIsabelTheme
import valenzuela.isabel.practica05_valenzuelaisabel.viewModel.AuthViewModel
import valenzuela.isabel.practica05_valenzuelaisabel.viewModel.PokemonViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database by lazy { PokemonDatabase.getDatabase(this) }
        val repository by lazy { PokemonRepository(database.pokemonDAO()) }

        val authViewModel = AuthViewModel(DataStoreManager(this))
        val pokemonViewModel: PokemonViewModel by viewModels { PokemonViewModelFactory(repository) }
        setContent {
            Practica05_ValenzuelaIsabelTheme {
                Box(modifier = Modifier.fillMaxSize()) {

                    // 1. Imagen de fondo global
                    Image(
                        painter = painterResource(id = R.drawable.background), // Reemplaza con tu recurso
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop // Llena toda la pantalla sin deformar
                    )

                    // 2. Capa de opacidad (Opcional pero recomendada)
                    // Ayuda a que el texto y las tarjetas se lean mejor
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.White.copy(alpha = 0.4f))
                    )

                    // 3. El controlador de navegación (Se dibuja encima del fondo)
                    AppNavigationController(authViewModel, pokemonViewModel)
                }
            }
        }
    }
}

class PokemonViewModelFactory(private val repository: PokemonRepository): ViewModelProvider.Factory {
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        return PokemonViewModel(repository) as T
    }
 }
