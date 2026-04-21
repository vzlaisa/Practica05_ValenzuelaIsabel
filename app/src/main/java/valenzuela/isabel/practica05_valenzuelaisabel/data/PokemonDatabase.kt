package valenzuela.isabel.practica05_valenzuelaisabel.data

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
import androidx.room.TypeConverters
import valenzuela.isabel.practica05_valenzuelaisabel.data.converters.PokemonTypeConverter
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonEntity
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonTypeCrossRef
import valenzuela.isabel.practica05_valenzuelaisabel.data.entity.PokemonTypeEntity

@Database(
    entities = [
        PokemonEntity::class,
        PokemonTypeEntity::class,
        PokemonTypeCrossRef::class],
    version = 5,
    exportSchema = false
)
@TypeConverters(PokemonTypeConverter::class)
abstract class PokemonDatabase: RoomDatabase() {

    abstract fun pokemonDAO(): PokemonDAO

    companion object {

        @Volatile // para que todos los hilos vean el mismo valor actualizado
        private var INSTANCE: PokemonDatabase? = null

        // singleton
        fun getDatabase(context: Context): PokemonDatabase {
            return INSTANCE ?: synchronized(this) { // evita que dos hilos creen la base al mismo tiempo
                // construye la base
                val instance = Room.databaseBuilder(
                                context.applicationContext,
                                PokemonDatabase::class.java,
                                "pokemon_database"
                            ).fallbackToDestructiveMigration(true).build()

                // la guarda en memoria
                INSTANCE = instance

                // return
                instance
            }
        }
    }

}