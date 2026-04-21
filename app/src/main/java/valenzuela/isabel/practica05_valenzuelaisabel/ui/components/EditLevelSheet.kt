package valenzuela.isabel.practica05_valenzuelaisabel.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditLevelSheet(
    currentLevel: Int,
    pokemonName: String,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit
) {
    var level by remember { mutableStateOf(currentLevel) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp, start = 24.dp, end = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Ajustar nivel de $pokemonName",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Selector de nivel
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                // Botón Bajar
                IconButton(
                    onClick = { if (level > 1) level-- },
                    modifier = Modifier.background(Color(0xFFA0E8FD), CircleShape)
                ) {
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = null)
                }

                Text(
                    text = "$level",
                    modifier = Modifier.padding(horizontal = 30.dp),
                    style = MaterialTheme.typography.displaySmall,
                    color = Color(0xfffe5150) // Rojo Pokémon
                )

                // Botón Subir
                IconButton(
                    onClick = { if (level < 100) level++ },
                    modifier = Modifier.background(Color(0xFFA0E8FD), CircleShape)
                ) {
                    Icon(Icons.Default.KeyboardArrowUp, contentDescription = null)
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            NormalButton(
                text = "Confirmar nivel",
                onClick = { onConfirm(level) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}