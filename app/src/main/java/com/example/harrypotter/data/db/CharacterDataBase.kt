package com.example.harrypotter.data.db

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.harrypotter.Utils.Companion.CHARACTER_DATABASE
import com.example.harrypotter.data.dao.CharacterDAO
import com.example.harrypotter.data.model.Character
import com.example.harrypotter.data.model.Favorite
import com.example.harrypotter.data.model.Like
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.harrypotter.utils.Converters


@Database(entities = [Character::class, Favorite::class, Like::class], version = 1)
@TypeConverters(Converters::class)
abstract class CharacterDataBase : RoomDatabase() {
    abstract fun characterDao(): CharacterDAO

    companion object {
        @Volatile
        private var instance: CharacterDataBase? = null

        fun getDatabase(context: Context): CharacterDataBase {

            // uniquement pour les tests, on vide la BDD à chaque fois (run from scratch), donc pas besoin
            // de gérer le changement de numéro de version
            // Ne pas oublier de retirer cette ligne à la fin !!!!
            if (context.deleteDatabase(CHARACTER_DATABASE)) Log.d("JC", "RESET de la BDD OK") else Log.d("JC", "RESET de la BDD PAS OK !!!")

            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    CharacterDataBase::class.java,
                    CHARACTER_DATABASE
                )
                    // Cette ligne provoque la suppression et la recréation de la base de données en cas de migration
                    // .fallbackToDestructiveMigration()
                    // Cette ligne provoque (en théorie) le préremplissage de la BDD, mais KO pour le moment :-(
                    // .addCallback(CharacterDatabaseCallback())
                    .build()
            }
        }
    }

    /**
     * Plutôt que de créer les données dans l'activité, on pourrait tout à fait le faire ici.
     */
    //TODO pour le moment, ça ne marche pas :-(
    /*private class CharacterDatabaseCallback() : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            Log.d("BDD", "création de la bdd")
            instance?.let { database ->
//                scope.launch {
                CoroutineScope(Dispatchers.IO).launch {
                    val characterDao = database.characterDao()
                    characterDao.deleteAllCharacters()
                    val initialCharacters = listOf(
                        Character(id = "9e3f7ce4-b9a7-4244-b709-dae5c1qsdqd8", name = "Yanis D", idPrim = 1),
                        Character(id = "9e3f7ce4-b9a7-4244-b709-qsdqdqdq", name = "Jerem D", idPrim = 2),
                    )
                    characterDao.insertAllCharacters(initialCharacters)
                }
            }
        }
    }*/
}