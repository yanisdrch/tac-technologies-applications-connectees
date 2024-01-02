package com.example.harrypotter

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import kotlinx.coroutines.flow.asStateFlow
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.harrypotter.data.repository.CharacterRepository
import com.example.harrypotter.data.model.Character
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

//class CharactersViewModel(private val repository: CharacterRepository) : ViewModel() {
class CharactersViewModel(private val repository: CharacterRepository) : ViewModel() {

    var idCharacter: MutableState<Long> = mutableStateOf(0L)

    // les données reçues de l'API
    private val _characters: MutableState<List<Character>> = mutableStateOf(emptyList())

    private val _selectedCharacter = MutableStateFlow<Character?>(null)

    private val _slytherinCharacters: MutableState<List<Character>> = mutableStateOf(emptyList())

    private val _gryffindorCharacters: MutableState<List<Character>> = mutableStateOf(emptyList())

    private val _ravenclawCharacters: MutableState<List<Character>> = mutableStateOf(emptyList())

    private val _hufflepuffCharacters: MutableState<List<Character>> = mutableStateOf(emptyList())

    private val _favoriteCharacters: MutableState<List<Character>> = mutableStateOf(emptyList())
    private val _likeCharacters: MutableState<List<Character>> = mutableStateOf(emptyList())

    // les données exposées à l'IHM
    val characters: State<List<Character>> = _characters

    val selectedCharacter: StateFlow<Character?> get() = _selectedCharacter.asStateFlow()

    val slytherinCharacters: State<List<Character>> = _slytherinCharacters

    val gryffindorCharacters: State<List<Character>> = _gryffindorCharacters

    val ravenclawCharacters: State<List<Character>> = _ravenclawCharacters

    val hufflepuffCharacters: State<List<Character>> = _hufflepuffCharacters

    val favoriteCharacters: State<List<Character>> = _favoriteCharacters

    // message d'erreur éventuel
    var errorMessage: String by mutableStateOf("")

    // au lancement on récupère les données de l'API
    init {
        Log.d("tag","init")
        refreshFavoriteCharacters()
        refreshCharacters()
    }

    fun refreshCharacters() {
        viewModelScope.launch {
            try {
                val charactersList = APIService.retrofitCharactersService.getCharacters()
                Log.d("CharactersViewModel", "Fetched ${charactersList.size} characters from API")
                withContext(Dispatchers.IO) {
                    charactersList.forEach { character ->
                        val id = repository.addCharacterToRoom(character)
                        Log.d("CharactersViewModel", "Inserted character with id $id into Room")
                    }
                }
                val charactersFromRoom = repository.getAllCharactersFromRoom()
                val slytherinCharactersFromRoom = repository.getSlytherinCharactersFromRoom()
                val gryffindorCharactersFromRoom = repository.getGryffindorCharactersFromRoom()
                val ravenclawCharactersFromRoom = repository.getRavenclawCharactersFromRoom()
                val hufflepuffCharactersFromRoom = repository.getHufflepuffCharactersFromRoom()
                Log.d("CharactersViewModel", "Retrieved ${charactersFromRoom.size} characters from Room")
                _characters.value = charactersFromRoom  // Update _characters with characters from Room
                _slytherinCharacters.value = slytherinCharactersFromRoom
                _gryffindorCharacters.value = gryffindorCharactersFromRoom
                _ravenclawCharacters.value = ravenclawCharactersFromRoom
                _hufflepuffCharacters.value = hufflepuffCharactersFromRoom
            } catch (e: Exception) {
                Log.e("CharactersViewModel", "Error refreshing characters", e)
                errorMessage = e.message.toString()
            }
        }
    }

    fun refreshFavoriteCharacters () {
        viewModelScope.launch {
            try {
                val favoriteCharactersFromRoom = repository.getFavoriteCharactersFromRoom()
                Log.d("CharactersViewModel", "Retrieved ${favoriteCharactersFromRoom.size} favorite characters from Room")
                _favoriteCharacters.value = favoriteCharactersFromRoom  // Update _characters with characters from Room
                
            } catch (e: Exception) {
                Log.e("CharactersViewModel", "Error refreshing favorite characters", e)
                errorMessage = e.message.toString()
            }
        }
    }
    fun refreshLikeCharacters () {
        viewModelScope.launch {
            try {
                val likeCharactersFromRoom = repository.getLikeCharactersFromRoom()
                Log.d("CharactersViewModel", "Retrieved ${likeCharactersFromRoom.size} favorite characters from Room")
                _likeCharacters.value = likeCharactersFromRoom  // Update _characters with characters from Room

            } catch (e: Exception) {
                Log.e("CharactersViewModel", "Error refreshing like characters", e)
                errorMessage = e.message.toString()
            }
        }
    }

    // un character (utilisé pour add, update....)
    var character by mutableStateOf(
        Character(
            actor = "",
            alive = false,
            alternateActors = emptyList(),
            alternateNames = emptyList(),
            ancestry = "",
            dateOfBirth = null,
            eyeColour = "",
            gender = "",
            hairColour = "",
            hogwartsStaff = false,
            hogwartsStudent = false,
            house = "",
            image = "",
            patronus = "",
            species = "",
            wand = Wand(wood = "", core = "", length = 0.0),
            wizard = false,
            yearOfBirth = null,
            id = "",
            name = ""
        )
    )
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

    fun getCharacter(characterId: String) {
        viewModelScope.launch {
            _selectedCharacter.emit(repository.getCharacterFromRoom(characterId))
        }
    }

    suspend fun addCharacter(character: com.example.harrypotter.data.model.Character): Long {
        idCharacter.value = repository.addCharacterToRoom(character)
        refreshCharacters() // Mise à jour manuelle des données car on n'a plus de Flow
        return idCharacter.value
    }

    suspend fun addFavorite(character: com.example.harrypotter.data.model.Character): Long {
        idCharacter.value = repository.addFavoriteToRoom(character)
        refreshFavoriteCharacters() // Mise à jour manuelle des données car on n'a plus de Flow
        return idCharacter.value
    }

    suspend fun deleteFavorite(character: com.example.harrypotter.data.model.Character) {
        repository.deleteFavoriteFromRoom(character)
        refreshFavoriteCharacters() // Mise à jour manuelle des données car on n'a plus de Flow

    }
suspend fun isLiked(character: com.example.harrypotter.data.model.Character): Boolean {
        return repository.isLiked(character)
    }
    suspend fun isFavorite(character: com.example.harrypotter.data.model.Character): Boolean {
        return repository.isFavorite(character)
    }
    suspend fun removeLike(character: com.example.harrypotter.data.model.Character) {
        repository.deleteLikeFromRoom(character)
        refreshLikeCharacters() // Mise à jour manuelle des données car on n'a plus de Flow
    }

    suspend fun addLike(character: com.example.harrypotter.data.model.Character): Long {
        idCharacter.value = repository.addLikeToRoom(character)
        refreshLikeCharacters() // Mise à jour manuelle des données car on n'a plus de Flow
        return idCharacter.value
    }

    suspend fun getFavoriteCharacter(): List<Character> {
        return repository.getFavoriteCharactersFromRoom()
    }
    suspend fun getLikeCharacter(): List<Character> {
        return repository.getLikeCharactersFromRoom()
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