package valenzuela.isabel.practica05_valenzuelaisabel.data.converters

import androidx.room.TypeConverter
import valenzuela.isabel.practica05_valenzuelaisabel.data.enums.PokemonType

class PokemonTypeConverter {

    @TypeConverter
    fun fromEnum(type: PokemonType): String {
        return type.name
    }

    @TypeConverter
    fun toEnum(data: String): PokemonType {
        return PokemonType.valueOf(data)
    }
}