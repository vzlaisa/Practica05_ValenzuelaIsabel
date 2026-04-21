package valenzuela.isabel.practica05_valenzuelaisabel.ui.screens

import android.annotation.SuppressLint
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import valenzuela.isabel.practica05_valenzuelaisabel.R
import valenzuela.isabel.practica05_valenzuelaisabel.ui.components.PokemonMenuButton
import valenzuela.isabel.practica05_valenzuelaisabel.ui.theme.Practica05_ValenzuelaIsabelTheme
import valenzuela.isabel.practica05_valenzuelaisabel.ui.utils.getGifLoader

@Composable
fun HomeScreen(
    username: String,
    onLogout: () -> Unit,
    onBolsaClick: () -> Unit,
    onCapturarClick: () -> Unit)
{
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
                .padding(bottom = 80.dp)     // Altura de la roca
                .offset(x = with(LocalDensity.current) { offsetX.toDp() }) // La animación mueve al pikachu
        ) {
            val gifLoader = getGifLoader()

            AsyncImage(
                model = "file:///android_asset/pikachu_run.gif",
                imageLoader = gifLoader,
                contentDescription = "Pikachu corriendo",
                modifier = Modifier.size(150.dp)
            )
        }

        // Contenido principal
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 10.dp, end = 26.dp, start = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            // Logo de pokemon
            Image(
                painter = painterResource(id = R.drawable.pokemon_logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .fillMaxWidth() // Que se estire a lo ancho de la pantalla
                    .height(210.dp) // Altura fija para controlar el espacio vertical
                    .padding(top = 40.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.height(30.dp))

            Text(
                text = "¡Qué gusto verte, ${username}!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text ="La aventura te espera",
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF375CA9)
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Menu
            Card(
                modifier = Modifier
                    .fillMaxWidth(),
                border = BorderStroke(2.dp, Color.Black),
                elevation = CardDefaults.elevatedCardElevation(10.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xfffe5150)),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        modifier = Modifier.padding(10.dp),
                        text = "MENU",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 2.5.sp
                    )

                    Spacer(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(Color.Black)
                    )

                    // Fila de botones
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFA0E8FD))
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        maxItemsInEachRow = 2
                    ) {
                        val buttonModifier = Modifier.fillMaxWidth(0.47f)
                        
                        PokemonMenuButton(
                            text = "Bolsa",
                            imageRes = R.drawable.bolsa_icon,
                            onClick = onBolsaClick,
                            modifier = buttonModifier
                        )

                        PokemonMenuButton(
                            text = "Capturar",
                            imageRes = R.drawable.capturar_icon,
                            onClick = onCapturarClick,
                            modifier = buttonModifier
                        )

                        PokemonMenuButton(
                            text = "Cerrar sesión",
                            imageRes = R.drawable.logout_icon,
                            onClick = onLogout,
                            modifier = Modifier.weight(1f).height(50.dp)
                        )
                    }
                }
            }

        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    Practica05_ValenzuelaIsabelTheme {
        HomeScreen("Isabel", {}, {}, {})
    }

}