package com.example.harrypotter

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.harrypotter.data.repository.CharacterRepository
import com.example.harrypotter.data.model.Character
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

//class CharactersViewModel(private val repository: CharacterRepository) : ViewModel() {
class CharactersViewModel(private val repository: CharacterRepository) : ViewModel() {

    var idCharacter: MutableState<Long> = mutableStateOf(0L)

    // les données reçues de l'API
    private val _characters: MutableState<List<Character>> = mutableStateOf(emptyList())

    // les données exposées à l'IHM
    val characters: State<List<Character>> = _characters

    // message d'erreur éventuel
    var errorMessage: String by mutableStateOf("")

    // au lancement on récupère les données de l'API
    init {
        Log.d("tag","init")
        refreshCharacters()
    }

    fun refreshCharacters() {
        viewModelScope.launch {
            try {
                // Utilisation de withContext pour effectuer l'opération Room sur un thread différent
                val charactersList = withContext(Dispatchers.IO) {
                    repository.getAllCharactersFromRoom()
                }
                _characters.value = charactersList
            } catch (e: Exception) {
                // Gestion des erreurs ici
                Log.e("CharactersViewModel", "Error refreshing characters", e)
                errorMessage = e.message.toString()
            }
        }
    }

    // un character (utilisé pour add, update....)
    var character by mutableStateOf(Character(0, "", ""))

    // on tente de récupée les données de l'API. Tout est interruptible (suspend function) ==> launch
    /*private fun getCharacters() {
        viewModelScope.launch {
            val apiService = APIService.retrofitCharactersService
            try {
                Log.d("tag","avant")
                val res = apiService.getCharacters()
                Log.d("tag","res = $res.size")
                _characters.value = apiService.getCharacters()
            } catch (e: Exception) {
                Log.d("tag","dans le catch")
                errorMessage = e.message.toString()
                Log.d("tag",errorMessage)
            }
        }
    }*/

    suspend fun getCharacter(characterId: Long): Character {
        return repository.getCharacterFromRoom(characterId)
    }

    suspend fun addCharacter(character: com.example.harrypotter.data.model.Character): Long {
        idCharacter.value = repository.addCharacterToRoom(character)
        refreshCharacters() // Mise à jour manuelle des données car on n'a plus de Flow
        return idCharacter.value
    }

    fun updateCharacter(character: Character) = viewModelScope.launch {
        repository.updateCharacterInRoom(character)
    }

    // à finir...
    fun deleteCharacter(character: Character) = viewModelScope.launch {
        repository.deleteCharacterFromRoom(character)
    }

    fun updateName(name: String) {
        character = character.copy(
            name = name
        )
    }



        class CharactersViewModelFactory(private val repository: CharacterRepository) : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(CharactersViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return CharactersViewModel(repository) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }

        }
}