package valenzuela.isabel.practica05_valenzuelaisabel.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import valenzuela.isabel.practica05_valenzuelaisabel.R
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.IconButton
import coil.compose.AsyncImage
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonWithTypes
import valenzuela.isabel.practica05_valenzuelaisabel.ui.theme.Practica05_ValenzuelaIsabelTheme
import valenzuela.isabel.practica05_valenzuelaisabel.ui.utils.getGifLoader

@Composable
fun PokemonCard(
    pokemonWithTypes: PokemonWithTypes,
    onDelete: () -> Unit,
    onUpdateLevel: () -> Unit
) {
    val gifLoader = getGifLoader()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .shadow(
            elevation = 10.dp,
            shape = RoundedCornerShape(12.dp),
            ambientColor = Color.Black,
            spotColor = Color.Black
        ),

        elevation = CardDefaults.elevatedCardElevation(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFA0E8FD))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp, 20.dp, 10.dp,20.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {

                // Imagen de fondo desde R
                Image(
                    painter = painterResource(id = R.drawable.marco),
                    contentDescription = null,
                    modifier = Modifier
                        .size(170.dp)
                )

                // GIF encima centrado
                AsyncImage(
                    model = pokemonWithTypes.pokemon.imagePath,
                    imageLoader = gifLoader,
                    contentDescription = pokemonWithTypes.pokemon.name,
                    modifier = Modifier.size(90.dp)
                )
            }

            Column(
                modifier = Modifier
                    .padding(10.dp)
            ) {
                Text(
                    text = pokemonWithTypes.pokemon.name,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .padding(5.dp)
                )
                Text(
                    text = pokemonWithTypes.types.joinToString("/") {
                        it.type.displayName
                    },
                    modifier = Modifier
                        .padding(5.dp)
                )

                Text(
                    text = "Nivel ${pokemonWithTypes.pokemon.level}",
                    modifier = Modifier
                        .padding(5.dp)
                )

                Spacer(Modifier.height(10.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(onClick = { onUpdateLevel() }) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Actualizar nivel"
                        )
                    }

                    IconButton(onClick = { onDelete() }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Eliminar",
                            tint = Color.Red
                        )
                    }
                }
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun PokemonCardPreview() {
    Practica05_ValenzuelaIsabelTheme {
        //PokemonCard(PokemonEntity(name = "Bulbasaur", number = "001", type = listOf<PokemonType>(PokemonType.GRASS, PokemonType.POISON), level = 5, imagePath = "file:///android_asset/bulbasaur.gif"), {}, {})
    }

}