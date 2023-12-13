package com.example.harrypotter.data.repository

import com.example.harrypotter.data.dao.CharacterDAO
import com.example.harrypotter.data.model.Character
import com.example.harrypotter.data.model.Favorite
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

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
