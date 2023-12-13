package com.example.harrypotter.data.repository

import com.example.harrypotter.data.dao.CharacterDAO
import com.example.harrypotter.data.model.Character
import com.example.harrypotter.data.model.Favorite
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import com.example.harrypotter.Wand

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

    suspend fun getCharacterFromRoom(id: Long): Character {
        return characterDao.getCharacter(id)
    }

    suspend fun getFavoriteCharactersFromRoom(): List<Character> {
        return withContext(Dispatchers.IO) {
            //add manually some characters to favorites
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
                    id = "1",
                    name = "Harry Potter"
                    // fill in other parameters as needed
                )
            )
            characterDao.getFavoriteCharacters()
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
}
