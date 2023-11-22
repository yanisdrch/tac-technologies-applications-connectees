package com.example.harrypotter

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class CharactersViewModel : ViewModel() {
    // les données reçues de l'API
    private val _characters = mutableStateOf<List<Character>>(listOf())

    // les données exposées à l'IHM
    val characters: State<List<Character>> = _characters

    // message d'erreur éventuel
    var errorMessage: String by mutableStateOf("")

    // au lancement on récupère les données de l'API
    init {
        getCharacters()
    }

    // on tente de récupée les données de l'API. Tout est interruptible (suspend function) ==> launch
    private fun getCharacters() {
        viewModelScope.launch {
            val apiService = APIService.retrofitCharactersService
            try {
                _characters.value = apiService.getCharacters()
            } catch (e: Exception) {
                errorMessage = e.message.toString()
            }
        }
    }
}