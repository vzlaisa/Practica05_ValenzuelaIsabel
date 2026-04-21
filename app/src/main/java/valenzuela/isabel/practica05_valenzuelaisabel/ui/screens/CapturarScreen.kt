package valenzuela.isabel.practica05_valenzuelaisabel.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import coil.compose.AsyncImage
import valenzuela.isabel.practica05_valenzuelaisabel.R
import valenzuela.isabel.practica05_valenzuelaisabel.data.PokemonDatabase
import valenzuela.isabel.practica05_valenzuelaisabel.data.PokemonRepository
import valenzuela.isabel.practica05_valenzuelaisabel.ui.components.NormalButton
import valenzuela.isabel.practica05_valenzuelaisabel.ui.theme.Practica05_ValenzuelaIsabelTheme
import valenzuela.isabel.practica05_valenzuelaisabel.ui.utils.getGifLoader
import valenzuela.isabel.practica05_valenzuelaisabel.viewModel.PokemonViewModel

@Composable
fun CapturarScreen(
    viewModel: PokemonViewModel,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.resetCaptureState()
    }

    val gifLoader = getGifLoader()
    val isCapturing = viewModel.isCapturing
    val capturedPokemons by viewModel.capturedPokemons.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // Imagen de fondo
        Image(
            painter = painterResource(id = R.drawable.capture_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            // Pokemon salvaje
            viewModel.wildPokemon?.let { pokemon ->

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    AsyncImage(
                        model = pokemon.imagePath,
                        imageLoader = gifLoader,
                        contentDescription = pokemon.name,
                        modifier = Modifier.size(150.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("¡Ha aparecido un ${pokemon.name} salvaje!")

                    Spacer(modifier = Modifier.height(12.dp))

                    NormalButton(
                        text = "¡Capturar!",
                        onClick = { viewModel.capturePokemon() }
                    )
                }
            }

            // Gif de capturar
            if (isCapturing) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .zIndex(10f),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = "file:///android_asset/capturing.gif",
                        imageLoader = gifLoader,
                        contentDescription = null,
                        modifier = Modifier.size(200.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(70.dp))
        }

        // Botones de abajo
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            NormalButton(
                text = "Buscar en la hierba",
                onClick = { viewModel.searchPokemon() },
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (viewModel.seFue) "El pokémon se fue" else "",
                color = Color(0xfffe5150),
                modifier = Modifier.height(24.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 20.dp,
                        shape = RoundedCornerShape(12.dp),
                        clip = false,
                        spotColor = Color(0xFFa5cce2),   // Color de la sombra proyectada
                        ambientColor = Color(0xFFa5cce2) // Color de la sombra ambiental
                    ),
                elevation = CardDefaults.elevatedCardElevation(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F8F8)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Pokémon capturados: ${capturedPokemons.size}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Lista
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(90.dp)
                            .background(Color.White.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                            .padding(8.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        items(capturedPokemons) { item ->
                            Text(
                                text = "${item.pokemon.name} - ${item.types.joinToString { it.type.displayName }}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    NormalButton(
                        text = "Regresar a la bolsa",
                        onClick = {
                            viewModel.releaseCapturedPokemons()
                            onBack()
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun CapturarScreenPreview() {
    Practica05_ValenzuelaIsabelTheme {
        CapturarScreen(PokemonViewModel(PokemonRepository(PokemonDatabase.getDatabase(LocalContext.current).pokemonDAO())), {})
    }

}