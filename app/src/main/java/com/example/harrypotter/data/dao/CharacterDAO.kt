package com.example.harrypotter.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.harrypotter.Utils.Companion.CHARACTER_TABLE
import com.example.harrypotter.Utils.Companion.FAVORITE_TABLE
import com.example.harrypotter.Utils.Companion.LIKE_TABLE
import com.example.harrypotter.data.model.Character
import com.example.harrypotter.data.model.Favorite
import com.example.harrypotter.data.model.Like
import com.example.harrypotter.data.repository.Characters
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDAO {


    @Query("SELECT * FROM $CHARACTER_TABLE ORDER BY id DESC")
    fun getCharacters(): List<Character>

    @Query("SELECT * FROM $CHARACTER_TABLE WHERE house = 'Slytherin' ORDER BY id DESC")
    fun getSlytherinCharacters(): List<Character>

    @Query("SELECT * FROM $CHARACTER_TABLE WHERE house = 'Gryffindor' ORDER BY id DESC")
    fun getGryffindorCharacters(): List<Character>

    @Query("SELECT * FROM $CHARACTER_TABLE WHERE house = 'Ravenclaw' ORDER BY id DESC")
    fun getRavenclawCharacters(): List<Character>

    @Query("SELECT * FROM $CHARACTER_TABLE WHERE house = 'Hufflepuff' ORDER BY id DESC")
    fun getHufflepuffCharacters(): List<Character>

    @Query("SELECT * FROM $CHARACTER_TABLE WHERE id = :id")
    suspend fun getCharacter(id: String): Character

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addComment(favorite: Favorite)

    @Query("DELETE FROM $FAVORITE_TABLE")
    fun deleteAllFavorites()
    @Query("DELETE FROM $LIKE_TABLE")
    fun deleteAllLike()
    @Query("SELECT * FROM $FAVORITE_TABLE")
    suspend fun getFavoriteCharacters(): List<Character>
    @Query("SELECT * FROM $LIKE_TABLE")
    suspend fun getLikeCharacters(): List<Character>
    //verify is a character is in the favorite table
    @Query("SELECT EXISTS(SELECT * FROM $FAVORITE_TABLE WHERE id = :id)")
    suspend fun isFavorite(id: String): Boolean
    //verify is a character is in the like table
    @Query("SELECT EXISTS(SELECT * FROM $LIKE_TABLE WHERE id = :id)")
    suspend fun isLike(id: String): Boolean
    @Query("DELETE FROM $FAVORITE_TABLE WHERE id = :id")
    suspend fun deleteFavorite(id: String)
    @Query("DELETE FROM $LIKE_TABLE WHERE id = :id")
    suspend fun deleteLike(id: String)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addCharacter(character: Character): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorite(favorite: Favorite): Long
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addLike(like: Like): Long
    @Update
    suspend fun updateCharacter(character: Character)

    @Delete
    suspend fun deleteCharacter(character: Character)

    @Insert
    suspend fun insertAllCharacters(characters: List<Character>)

    @Query("DELETE FROM $CHARACTER_TABLE")
    fun deleteAllCharacters()

}