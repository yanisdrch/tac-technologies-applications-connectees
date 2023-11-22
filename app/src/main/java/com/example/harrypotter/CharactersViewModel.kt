package com.example.harrypotter

import android.util.Log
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
        Log.d("tag","init")
        getCharacters()
    }

    // on tente de récupée les données de l'API. Tout est interruptible (suspend function) ==> launch
    private fun getCharacters() {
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
    }
}