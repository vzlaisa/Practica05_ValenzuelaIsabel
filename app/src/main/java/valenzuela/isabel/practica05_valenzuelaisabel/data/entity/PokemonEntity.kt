package valenzuela.isabel.practica05_valenzuelaisabel.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import valenzuela.isabel.practica05_valenzuelaisabel.data.enums.PokemonType

@Entity(
    tableName = "pokemon_table",
    indices = [Index(value = ["number"], unique = true)]
)
data class PokemonEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val number: String,
    val level: Int = 1,
    val imagePath: String
) {
}