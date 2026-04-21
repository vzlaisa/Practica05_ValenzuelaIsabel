package valenzuela.isabel.practica05_valenzuelaisabel.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import valenzuela.isabel.practica05_valenzuelaisabel.data.enums.PokemonType

@Entity(
    tableName = "pokemon_type_cross_ref",
    primaryKeys = ["pokemonId", "type"],
    foreignKeys = [
        ForeignKey(
            entity = PokemonEntity::class,
            parentColumns = ["id"],
            childColumns = ["pokemonId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class PokemonTypeCrossRef(
    val pokemonId: Int,
    val type: PokemonType
)