package valenzuela.isabel.practica05_valenzuelaisabel.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonEntity
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonTypeEntity
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonTypeCrossRef
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonWithTypes
import valenzuela.isabel.practica05_valenzuelaisabel.data.enums.PokemonType

@Dao
interface PokemonDAO {

    @Transaction
    @Query("SELECT * FROM pokemon_table ORDER BY number ASC")
    fun getAll(): Flow<List<PokemonWithTypes>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPokemon(pokemon: PokemonEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTypes(types: List<PokemonTypeEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrossRefs(crossRefs: List<PokemonTypeCrossRef>)

    @Query("DELETE FROM pokemon_table WHERE number = :number")
    suspend fun deleteByNumber(number: String): Int

    @Transaction
    @Query("""
        SELECT DISTINCT p.* FROM pokemon_table p
        LEFT JOIN pokemon_type_cross_ref r ON p.id = r.pokemonId
        WHERE (:name IS NULL OR p.name LIKE '%' || :name || '%')
        AND (:minLevel IS NULL OR p.level >= :minLevel)
        AND (:type IS NULL OR p.id IN (
            SELECT pokemonId FROM pokemon_type_cross_ref WHERE type = :type
        ))
        ORDER BY p.number ASC
    """)
    fun filterPokemons(
        name: String?,
        minLevel: Int?,
        type: PokemonType?
    ): Flow<List<PokemonWithTypes>>

    @Query("UPDATE pokemon_table SET level = :newLevel WHERE number = :number")
    suspend fun updateLevel(number: String, newLevel: Int)
}