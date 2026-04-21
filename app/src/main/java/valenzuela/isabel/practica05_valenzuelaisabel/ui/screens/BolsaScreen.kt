package valenzuela.isabel.practica05_valenzuelaisabel.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import valenzuela.isabel.practica05_valenzuelaisabel.R
import valenzuela.isabel.practica05_valenzuelaisabel.data.PokemonDatabase
import valenzuela.isabel.practica05_valenzuelaisabel.data.PokemonRepository
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonWithTypes
import valenzuela.isabel.practica05_valenzuelaisabel.data.enums.PokemonType
import valenzuela.isabel.practica05_valenzuelaisabel.ui.components.DeleteConfirmationSheet
import valenzuela.isabel.practica05_valenzuelaisabel.ui.components.EditLevelSheet
import valenzuela.isabel.practica05_valenzuelaisabel.ui.components.PokemonCard
import valenzuela.isabel.practica05_valenzuelaisabel.ui.theme.Practica05_ValenzuelaIsabelTheme
import valenzuela.isabel.practica05_valenzuelaisabel.viewModel.PokemonViewModel

@Composable
fun BolsaScreen(
    viewModel: PokemonViewModel
) {
    var search by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf<PokemonType?>(null) }
    var minLevel by remember { mutableFloatStateOf(0f) }

    val pokemons by viewModel.filteredPokemons.collectAsStateWithLifecycle()

    var pokemonAEliminar by remember { mutableStateOf<PokemonWithTypes?>(null) }
    var pokemonAEditar by remember { mutableStateOf<PokemonWithTypes?>(null) }

    // Lanzar la actualización cada vez que cambie un filtro
    LaunchedEffect(search, minLevel, selectedType) {
        viewModel.updateFilters(search, minLevel.toInt(), selectedType)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(50.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Titulo
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.bolsa_icon),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(end = 10.dp)
                            .size(50.dp)
                    )

                    Text(
                        text = "Bolsa de Pokémon",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Filtrar por nombre
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    label = { Text("Buscar por nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Filtrar por nivel
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Nivel mínimo:",
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "${minLevel.toInt()}",
                        color = Color(0xfffe5150), // Rojo para resaltar el valor
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                Slider(
                    value = minLevel,
                    onValueChange = { minLevel = it },
                    valueRange = 0f..50f,
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xfffe5150),
                        activeTrackColor = Color(0xfffe5150)
                    )
                )

                Spacer(modifier = Modifier.height(15.dp))

                // Filtrar por tipo
                Text(
                    text = "Filtrar por tipo",
                    modifier = Modifier.align(Alignment.Start),
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(8.dp))

                val tipos = PokemonType.entries
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(tipos) { type ->
                        FilterChip(
                            selected = selectedType == type,
                            onClick = {
                                selectedType = if (selectedType == type) null else type
                            },
                            label = { Text(type.displayName) }
                        )
                    }
                }
            }
        }

        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.Black)
        )

        if (pokemons.isEmpty()) {
            Text(
                text = "No se han encontrado Pokémons para mostrar",
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(30.dp))
        } else {
            // Cargar pokemons
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(5.dp, 12.dp)
            ) {
                items(pokemons) { item ->
                    PokemonCard(
                        item,
                        { pokemonAEliminar = item },
                        { pokemonAEditar = item }
                    )
                }
            }
        }

        pokemonAEliminar?.let { item ->
            DeleteConfirmationSheet(
                pokemonName = item.pokemon.name,
                onDismiss = {
                    pokemonAEliminar = null
                },
                onConfirm = {
                    viewModel.deletePokemon(item.pokemon.number)
                    pokemonAEliminar = null
                }
            )
        }

        pokemonAEditar?.let { item ->
            EditLevelSheet(
                currentLevel = item.pokemon.level,
                pokemonName = item.pokemon.name,
                onDismiss = { pokemonAEditar = null },
                onConfirm = { nuevoNivel ->
                    viewModel.updatePokemonLevel(item, nuevoNivel)
                    pokemonAEditar = null
                }
            )
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun BolsaScreenPreview() {
    Practica05_ValenzuelaIsabelTheme {
        BolsaScreen(PokemonViewModel(PokemonRepository(PokemonDatabase.getDatabase(LocalContext.current).pokemonDAO())))
    }

}