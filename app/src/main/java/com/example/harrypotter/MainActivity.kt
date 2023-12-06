package com.example.harrypotter

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.example.harrypotter.data.model.Character
import com.example.harrypotter.ui.theme.HarrypotterTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private var lastId: Long = 0

    // le viewmodel doit connaître le repository. On utilise donc une Factory.
    val charactersViewModel: CharactersViewModel by viewModels {
        CharactersViewModel.CharactersViewModelFactory((application as CharacterApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HarrypotterTheme {
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

                    LaunchedEffect(key1 = "toto") {
                        lifecycleScope.launch {
                            for (i in 1..10) {
                                val character = Character(id = "9e3f7ce4-b9a7-4244-b709-dae5c1qsdqd8", name = "Yanis D", idPrim = 1)
                                val idCharacter: Long = charactersViewModel.addCharacter(character)
                                lastId = idCharacter

                                Log.d("BDD", "insert livre $i - $idCharacter")
                                /*
                                for (j in 1..3) {
                                    val comment = Comment(0, "comment $i-$j", "pseudo $i-$j", bookId = idBook.toInt())
                                    charactersViewModel.addComment(comment)
                                    Log.d("BDD", "insert comment $i-$j,  pseudo $i-$j, bookId = ${idBook.toInt()}")
                                }
                                */

                            }
                        }
                    }
                    AfficheListeCharacters(charactersViewModel)
                }
            }
        }
    }
}

@Composable
fun AfficheListeCharacters(vm: CharactersViewModel) {
    // on écoute les variables du viewmodel
    val characters by vm.characters
    val lastId by vm.idCharacter

    Column {
        val scope = rememberCoroutineScope()
        Button(
            // pour le moment, l'ajout est en dur. A terme, il fera appel à (au choix) une
            // activité, un composable, une boite de dialogue
            onClick = {
                scope.launch {
                    val idCharacter: Long = vm.addCharacter(Character(0, "roro", "titi"))
//                        lastId = idCharacter

                    Log.d("BDD", "ajout du livre n° $idCharacter")
                    /*
                    for (j in 1..3) {
                        val comment = Comment(0, "comment $idCharacter-$j", "pseudo $idCharacter-$j", bookId = idCharacter.toInt())
                        vm.addComment(comment)
                        Log.d("BDD", "insert comment $idCharacter-$j,  pseudo $idCharacter-$j, bookId = ${idCharacter.toInt()}")


                    }
                    */

                }
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "Cliquez-moi pour ajouter un livre")
        }
        Button(
            enabled = (lastId > 0),
            // pour affcher les comentaires (juste pour test)
            onClick = {
                scope.launch {
                    // pour traiter retour de Map
                    val character = vm.getCharacter(lastId)


                        // book contient l'objet Book
                        // comments contient une liste d'objets Comment associés au livre

                        // Vous pouvez accéder aux propriétés de Book, par exemple :
                        val characterName = character.name


                        // Et parcourir les commentaires si nécessaire :
                }
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "comments ?")
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(characters) { character ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Text(character.id.toString())
                        Text(character.name)
                    }
                }
            }
        }
    }
}
