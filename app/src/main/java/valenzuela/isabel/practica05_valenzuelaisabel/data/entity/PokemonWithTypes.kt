package valenzuela.isabel.practica05_valenzuelaisabel.data.entity

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class PokemonWithTypes(
    @Embedded
    val pokemon: PokemonEntity,

    @Relation(
        parentColumn = "id", // id pokemon entity
        entityColumn = "type", // id pokemon type entity
        associateBy = Junction(
            PokemonTypeCrossRef::class,
            parentColumn = "pokemonId",
            entityColumn = "type")
    )

    val types: List<PokemonTypeEntity>
) {
}