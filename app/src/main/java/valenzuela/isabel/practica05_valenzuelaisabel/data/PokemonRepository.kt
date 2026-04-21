package valenzuela.isabel.practica05_valenzuelaisabel.data

import kotlinx.coroutines.flow.Flow
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonEntity
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonTypeCrossRef
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonTypeEntity
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonWithTypes
import valenzuela.isabel.practica05_valenzuelaisabel.data.enums.PokemonType

class PokemonRepository(private val pokemonDAO: PokemonDAO) {

    val allPokemons: Flow<List<PokemonWithTypes>> = pokemonDAO.getAll()

    fun filterPokemons(name: String?, minLevel: Int?, type: PokemonType?): Flow<List<PokemonWithTypes>> {
        return pokemonDAO.filterPokemons(name, minLevel, type)
    }

    suspend fun add(pokemon: PokemonEntity, types: List<PokemonType>) {
        // Insertar el pokémon y recuperar el id
        val pokemonId = pokemonDAO.insertPokemon(pokemon).toInt()

        // Registrar los tipos en su tabla
        val typeEntities = types.map { PokemonTypeEntity(it) }
        pokemonDAO.insertTypes(typeEntities)

        // Crear la relación en la tabla intermedia
        val crossRefs = types.map {
            PokemonTypeCrossRef(pokemonId = pokemonId, type = it)
        }
        pokemonDAO.insertCrossRefs(crossRefs)
    }

    suspend fun delete(number: String): String? {
        val eliminado = pokemonDAO.deleteByNumber(number)

        return if (eliminado == 1) number else null
    }

    suspend fun updateLevel(number: String, newLevel: Int) {
        pokemonDAO.updateLevel(number, newLevel)
    }
}