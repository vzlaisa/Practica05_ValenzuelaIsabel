package valenzuela.isabel.practica05_valenzuelaisabel.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import valenzuela.isabel.practica05_valenzuelaisabel.data.enums.PokemonType

@Entity(tableName = "type_table")
data class PokemonTypeEntity (
    @PrimaryKey
    val type: PokemonType
)
