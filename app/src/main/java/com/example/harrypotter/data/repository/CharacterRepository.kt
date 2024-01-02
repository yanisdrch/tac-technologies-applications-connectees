package com.example.harrypotter.data.repository

import com.example.harrypotter.data.dao.CharacterDAO
import com.example.harrypotter.data.model.Character
import com.example.harrypotter.data.model.Favorite
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import com.example.harrypotter.Wand
import com.example.harrypotter.data.model.Like

// permet de définir un nouveau type sans créer une classe de données car juste une liste à gérer
typealias Characters = List<Character>

// Le Repository est une classe, mais créée une seule fois lors du lancement de l'application (cf. BookApplication)
class CharacterRepository(private val characterDao: CharacterDAO) {

    suspend fun getAllCharactersFromRoom(): List<Character> {
        return withContext(Dispatchers.IO) {
            characterDao.getCharacters()
        }
    }

    suspend fun getSlytherinCharactersFromRoom(): List<Character> {
        return withContext(Dispatchers.IO) {
            characterDao.getSlytherinCharacters()
        }
    }

    suspend fun getGryffindorCharactersFromRoom(): List<Character> {
        return withContext(Dispatchers.IO) {
            characterDao.getGryffindorCharacters()
        }
    }

    suspend fun getRavenclawCharactersFromRoom(): List<Character> {
        return withContext(Dispatchers.IO) {
            characterDao.getRavenclawCharacters()
        }
    }

    suspend fun getHufflepuffCharactersFromRoom(): List<Character> {
        return withContext(Dispatchers.IO) {
            characterDao.getHufflepuffCharacters()
        }
    }

    suspend fun getCharacterFromRoom(id: String): Character {
        return characterDao.getCharacter(id)
    }

    suspend fun getFavoriteCharactersFromRoom(): List<Character> {
        return withContext(Dispatchers.IO) {
            //add manually some characters to favorites
            /*
            characterDao.addFavorite(
                Favorite(
                    actor = "Daniel Radcliffe",
                    alive = true,
                    ancestry = "half-blood",
                    eyeColour = "green",
                    gender = "male",
                    hairColour = "black",
                    hogwartsStaff = false,
                    hogwartsStudent = true,
                    house = "Gryffindor",
                    image = "https://example.com/harry_potter.png",
                    patronus = "stag",
                    species = "human",
                    wand = Wand("phoenix tail feather", null, 	"holly"),
                    wizard = true,
                    id = "9e3f7ce4-b9a7-4244-b709-dae5c1f1d4a8",
                    name = "Harry Potter"
                    // fill in other parameters as needed
                )
            )*/
            characterDao.getFavoriteCharacters()
        }
    }

    suspend fun getLikeCharactersFromRoom(): List<Character> {
        return withContext(Dispatchers.IO) {
            characterDao.getLikeCharacters()
        }
    }
    suspend fun addCharacterToRoom(character: Character): Long {
        return characterDao.addCharacter(character)
    }

    suspend fun updateCharacterInRoom(character: Character) {
        return characterDao.updateCharacter(character)
    }

    suspend fun deleteCharacterFromRoom(character: Character) {
        return characterDao.deleteCharacter(character)
    }

    suspend fun isFavorite(character: Character): Boolean {
        return characterDao.isFavorite(character.id)
    }


    suspend fun deleteLikeFromRoom(character: Character) {
        return characterDao.deleteLike(character.id)
    }
    suspend fun isLiked(character: Character): Boolean {
        return characterDao.isLike(character.id)
    }

    suspend fun addFavoriteToRoom(character: Character): Long {
        return characterDao.addFavorite(character.toFavorite())
    }

    suspend fun deleteFavoriteFromRoom(character: Character) {
        return characterDao.deleteFavorite(character.id)
    }

    suspend fun addLikeToRoom(character: Character): Long {
        return characterDao.addLike(character.toLike())
    }

    fun Character.toFavorite(): Favorite {
        return Favorite(
            actor = this.actor,
            alive = this.alive,
            alternateActors = this.alternateActors,
            alternateNames = this.alternateNames,
            ancestry = this.ancestry,
            dateOfBirth = this.dateOfBirth,
            eyeColour = this.eyeColour,
            gender = this.gender,
            hairColour = this.hairColour,
            hogwartsStaff = this.hogwartsStaff,
            hogwartsStudent = this.hogwartsStudent,
            house = this.house,
            image = this.image,
            patronus = this.patronus,
            species = this.species,
            wand = this.wand,
            wizard = this.wizard,
            yearOfBirth = this.yearOfBirth,
            id = this.id,
            name = this.name
        )
    }

    fun Character.toLike(): Like {
        return Like(
            actor = this.actor,
            alive = this.alive,
            alternateActors = this.alternateActors,
            alternateNames = this.alternateNames,
            ancestry = this.ancestry,
            dateOfBirth = this.dateOfBirth,
            eyeColour = this.eyeColour,
            gender = this.gender,
            hairColour = this.hairColour,
            hogwartsStaff = this.hogwartsStaff,
            hogwartsStudent = this.hogwartsStudent,
            house = this.house,
            image = this.image,
            patronus = this.patronus,
            species = this.species,
            wand = this.wand,
            wizard = this.wizard,
            yearOfBirth = this.yearOfBirth,
            id = this.id,
            name = this.name
        )
    }
}
