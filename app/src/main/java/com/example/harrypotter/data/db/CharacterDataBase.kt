package com.example.harrypotter.data.db

import android.content.Context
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

            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    CharacterDataBase::class.java,
                    CHARACTER_DATABASE
                )
                    .build()
            }
        }
    }
}