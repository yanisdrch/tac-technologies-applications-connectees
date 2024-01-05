package com.example.harrypotter.data.db

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.harrypotter.Utils.Companion.CHARACTER_DATABASE
import com.example.harrypotter.data.dao.CharacterDAO
import com.example.harrypotter.data.model.Character
import com.example.harrypotter.data.model.Favorite
import com.example.harrypotter.data.model.Like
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
}