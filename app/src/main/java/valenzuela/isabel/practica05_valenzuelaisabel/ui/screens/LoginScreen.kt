package valenzuela.isabel.practica05_valenzuelaisabel.ui.screens

import android.annotation.SuppressLint
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import valenzuela.isabel.practica05_valenzuelaisabel.R
import valenzuela.isabel.practica05_valenzuelaisabel.data.DataStoreManager
import valenzuela.isabel.practica05_valenzuelaisabel.ui.components.NormalButton
import valenzuela.isabel.practica05_valenzuelaisabel.ui.theme.Practica05_ValenzuelaIsabelTheme
import valenzuela.isabel.practica05_valenzuelaisabel.ui.utils.getGifLoader
import valenzuela.isabel.practica05_valenzuelaisabel.viewModel.AuthViewModel

@Composable
fun LoginScreen(
    viewModel: AuthViewModel
) {

    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    // Configurar transición infinita
    val infiniteTransition = rememberInfiniteTransition(label = "PokemonRun")

    // Obtener el ancho de la pantalla para la animación
    val configuration = LocalConfiguration.current
    val screenWidthPx = with(LocalDensity.current) { configuration.screenWidthDp.dp.toPx() }

    // Animar el valor de X desde el inicio (fuera a la izquierda) hasta el final
    val offsetX by infiniteTransition.animateFloat(
        initialValue = -200f, // Empieza un poco antes del borde izquierdo
        targetValue = screenWidthPx + 200f, // Termina un poco después del borde derecho
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5000, easing = LinearEasing), // 5 seg de animación
            repeatMode = RepeatMode.Restart
        ),
        label = "XPos"
    )

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Decoración de roca (se dibuja primero para estar atrás si es necesario)
        Image(
            painter = painterResource(id = R.drawable.rock),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .align(Alignment.BottomCenter), // Para que esté abajo
            contentScale = ContentScale.FillWidth
        )

        // Gif arriba de la roca
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart) // Alineación base a la izquierda
                .padding(bottom = 100.dp)     // Altura de la roca
                .offset(x = with(LocalDensity.current) { offsetX.toDp() }) // La animación mueve al pikachu
        ) {
            val gifLoader = getGifLoader()

            AsyncImage(
                model = "file:///android_asset/pokeball_spin.gif",
                imageLoader = gifLoader,
                contentDescription = "Pokeball girando",
                modifier = Modifier.size(80.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {
            Text(
                text = "Silencio... hay un Pokémon cerca.",
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text ="Identifícate para investigar",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF375CA9)
            )
            Spacer(modifier = Modifier.height(25.dp))


            OutlinedTextField(
                value = user,
                onValueChange = { user = it },
                label = { Text("Nombre de usuario") },
                modifier = Modifier
                    .fillMaxWidth()
            )

            OutlinedTextField(
                value = pass,
                onValueChange = { pass = it },
                label = { Text("Contraseña") },
                modifier = Modifier
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(28.dp))

            NormalButton(
                text = "Ingresar",
                onClick = { viewModel.login(user, pass) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    Practica05_ValenzuelaIsabelTheme {
        LoginScreen(AuthViewModel(DataStoreManager(LocalContext.current)))
    }
}