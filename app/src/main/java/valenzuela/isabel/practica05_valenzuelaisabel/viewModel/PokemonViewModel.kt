package valenzuela.isabel.practica05_valenzuelaisabel.viewModel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonEntity
import valenzuela.isabel.practica05_valenzuelaisabel.data.PokemonRepository
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonTypeEntity
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonWithTypes
import valenzuela.isabel.practica05_valenzuelaisabel.data.enums.PokemonType
import kotlin.coroutines.cancellation.CancellationException

class PokemonViewModel(private val repository: PokemonRepository): ViewModel() {

    // Lista estática de pokemons que pueden aparecer en la hierba (como pool de datos)
    val availablePokemons = listOf(
        PokemonEntity(name = "Bulbasaur", number = "001", level = 5, imagePath = "file:///android_asset/bulbasaur.gif"),
        PokemonEntity(name = "Ivysaur", number = "002", level = 10, imagePath = "file:///android_asset/ivysaur.gif"),
        PokemonEntity(name = "Venusaur", number = "003", level = 20, imagePath = "file:///android_asset/venusaur.gif"),
        PokemonEntity(name = "Charmander", number = "004", level = 5, imagePath = "file:///android_asset/charmander.gif"),
        PokemonEntity(name = "Charmeleon", number = "005", level = 10, imagePath = "file:///android_asset/charmeleon.gif"),
        PokemonEntity(name = "Charizard", number = "006", level = 20, imagePath = "file:///android_asset/charizard.gif"),
        PokemonEntity(name = "Squirtle", number = "007", level = 5, imagePath = "file:///android_asset/squirtle.gif"),
        PokemonEntity(name = "Wartortle", number = "008", level = 10, imagePath = "file:///android_asset/wartortle.gif"),
        PokemonEntity(name = "Blastoise", number = "009", level = 20, imagePath = "file:///android_asset/blastoise.gif"),
        PokemonEntity(name = "Pikachu", number = "025", level = 8, imagePath = "file:///android_asset/pikachu.gif"),
        PokemonEntity(name = "Raichu", number = "026", level = 15, imagePath = "file:///android_asset/raichu.gif"),
        PokemonEntity(name = "Jigglypuff", number = "039", level = 7, imagePath = "file:///android_asset/jigglypuff.gif"),
        PokemonEntity(name = "Gengar", number = "094", level = 18, imagePath = "file:///android_asset/gengar.gif"),
        PokemonEntity(name = "Onix", number = "095", level = 12, imagePath = "file:///android_asset/onix.gif"),
        PokemonEntity(name = "Eevee", number = "133", level = 6, imagePath = "file:///android_asset/eevee.gif"),
        PokemonEntity(name = "Snorlax", number = "143", level = 20, imagePath = "file:///android_asset/snorlax.gif"),
        PokemonEntity(name = "Dragonite", number = "149", level = 25, imagePath = "file:///android_asset/dragonite.gif")
    )

    // Mapa que asocia el número del pokemon con sus tipos (necesario por la estructura relacional)
    private val pokemonTypesMap = mapOf(
        "001" to listOf(PokemonType.PLANTA, PokemonType.VENENO),
        "002" to listOf(PokemonType.PLANTA, PokemonType.VENENO),
        "003" to listOf(PokemonType.PLANTA, PokemonType.VENENO),
        "004" to listOf(PokemonType.FUEGO),
        "005" to listOf(PokemonType.FUEGO),
        "006" to listOf(PokemonType.FUEGO, PokemonType.VOLADOR),
        "007" to listOf(PokemonType.AGUA),
        "008" to listOf(PokemonType.AGUA),
        "009" to listOf(PokemonType.AGUA),
        "025" to listOf(PokemonType.ELECTRICO),
        "026" to listOf(PokemonType.ELECTRICO),
        "039" to listOf(PokemonType.NORMAL, PokemonType.HADA),
        "094" to listOf(PokemonType.FANTASMA, PokemonType.VENENO),
        "095" to listOf(PokemonType.ROCA, PokemonType.TIERRA),
        "133" to listOf(PokemonType.NORMAL),
        "143" to listOf(PokemonType.NORMAL),
        "149" to listOf(PokemonType.DRAGON, PokemonType.VOLADOR)
    )

    private var captureJob: Job? = null

    // Estado del pokemon que aparece actualmente en la pantalla de captura
    var wildPokemon by mutableStateOf<PokemonEntity?>(null)
        private set

    // Para mostrar lo que se ha atrapado en la sesión
    // _ permite que el ViewModel cambie su contenido
    private val _capturedPokemons = MutableStateFlow<List<PokemonWithTypes>>(emptyList())

    // La iu observa los datos para dibujarlos en la pantalla.
    // Al no ser mutable, protege los datos: la interfaz puede ver los Pokémon, pero no tiene permisos para borrarlos o alterarlos directamente.
    val capturedPokemons = _capturedPokemons.asStateFlow()

    // Estados para manejar la animación de captura y mensajes de error
    var isCapturing by mutableStateOf(false)
        private set

    var seFue by mutableStateOf(false)
        private set

    // Estados de búsqueda de filtros
    private val _searchQuery = MutableStateFlow("")
    private val _minLevelQuery = MutableStateFlow(0)
    private val _typeQuery = MutableStateFlow<PokemonType?>(null)

    /**Selecciona un pokemon aleatorio de la lista disponible */
    fun searchPokemon() {
        captureJob?.cancel()

        isCapturing = false
        seFue = false
        wildPokemon = availablePokemons.random()
    }

    /** Limpia la lista de la sesión actual */
    fun releaseCapturedPokemons() {
        _capturedPokemons.value = emptyList()
    }

    /**
     * Lógica de captura con probabilidad. Si tiene éxito, persiste el pokemon
     * en la DB y lo añade a la lista de la sesión.
     */
     fun capturePokemon() {
        wildPokemon?.let { pokemon ->

            captureJob = viewModelScope.launch {
                try {
                    isCapturing = true

                    // Para simular la captura (gif)
                    delay(6000)

                    val success = (1..100).random()

                    if (success > 50) {
                        val types = pokemonTypesMap[pokemon.number]?: emptyList()

                        // Persistencia en base de datos relacional
                        addPokemon(pokemon, types)

                        // Actualización de la lista visual de la sesión
                        val capturedWithTypes = PokemonWithTypes(
                            pokemon = pokemon,
                            types = types.map { PokemonTypeEntity(it) }
                        )
                        _capturedPokemons.value += capturedWithTypes

                        seFue = false
                    } else {
                        seFue = true
                    }

                    isCapturing = false
                    wildPokemon = null
                } catch (e: CancellationException) {
                    // Si el usuario picó "Buscar en la hierba", la corrutina termina aquí silenciosamente
                    isCapturing = false
                }
            }

        }
    }

    /** Observa la base de datos completa */
    val pokemonsState: StateFlow<List<PokemonWithTypes>> = repository.allPokemons
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    /** Inserta un Pokémon y sus relaciones de tipo en la DB */
    fun addPokemon(pokemon: PokemonEntity, types: List<PokemonType>) {
        viewModelScope.launch {
            repository.add(pokemon, types)
        }
    }

    /** Reinicia el estado de la captura */
    fun resetCaptureState() {
        wildPokemon = null
        seFue = false
        isCapturing = false
        _capturedPokemons.value = emptyList()
    }

    /** Elimina un Pokémon por su número */
    fun deletePokemon(number: String) {
        viewModelScope.launch {
            repository.delete(number)
        }
    }

    /**
     * Observa la base de datos aplicando filtros en tiempo real
     * flatMapLatest asegura que si los filtros cambian rápido, solo se procese la última consulta.
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    val filteredPokemons: StateFlow<List<PokemonWithTypes>> = combine(
        _searchQuery, _minLevelQuery, _typeQuery
    ) { query, level, type ->
        Triple(query, level, type)
    }.flatMapLatest { (query, level, type) ->
        repository.filterPokemons(
            name = query.ifBlank { null },
            minLevel = if (level > 0) level else null,
            type = type
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    /** Actualiza los valores de los filtros para disparar la búsqueda reactiva */
    fun updateFilters(name: String, level: Int, type: PokemonType?) {
        _searchQuery.value = name
        _minLevelQuery.value = level
        _typeQuery.value = type
    }

    /** Actualiza el nivel del Pokémon */
    fun updatePokemonLevel(pokemonWithTypes: PokemonWithTypes, newLevel: Int) {
        viewModelScope.launch {
            val pokemonCopia = pokemonWithTypes.pokemon.copy(level = newLevel)

            repository.updateLevel(pokemonCopia.number, pokemonCopia.level)
        }
    }
}