@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.harrypotter

import android.content.ActivityNotFoundException
import android.content.Intent
import android.icu.util.Calendar
import android.net.Uri
import android.provider.CalendarContract
import android.util.Log
import coil.compose.rememberImagePainter
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Surface

@Composable
fun All(navController: NavHostController, vm : CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        Column(modifier = Modifier.padding(16.dp)) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.characters.value) { character ->
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .clickable {
                                    navController.navigate("characterDetail/${character.id}") // Navigate to a new screen
                                },
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(0.dp, 0.dp, 16.dp, 0.dp)
                            ) {
                                Row ( modifier = Modifier.fillMaxHeight(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val image = rememberAsyncImagePainter(model = character.image)
                                    Image(
                                        painter = image,
                                        contentDescription = "Character Image",
                                        modifier = Modifier.size(50.dp)
                                    )
                                    Text(
                                        character.name,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                        }
                        Divider()
                    }
                }
            }
        }
    } else {
        Text(vm.errorMessage)
    }
}

@Composable
fun Slytherin(navController: NavHostController, vm : CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        Column(modifier = Modifier
            .padding(26.dp)
            .background(Color(0xFF2a623d))) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.slytherinCharacters.value) { character ->
                    val image = rememberImagePainter(data = character.image)
                    ListItem(
                        leadingContent = { Image(painter = image, contentDescription = character.name, modifier = Modifier.size(70.dp)) },
                        headlineText = { Text( text = character.name, style = TextStyle(color = Color.White))},
                        supportingText = { Text(text = character.actor, style = TextStyle(color = Color.White)) },
                        colors = ListItemDefaults.colors(
                            containerColor = Color.Transparent,
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    /*Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .clickable {
                                    navController.navigate("characterDetail/${character.id}") // Navigate to a new screen
                                },
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(0.dp, 0.dp, 16.dp, 0.dp)
                            ) {
                                Row ( modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    val image = rememberImagePainter(data = character.image)
                                    Image(
                                        painter = image,
                                        contentDescription = "Character Image",
                                        modifier = Modifier
                                            .size(70.dp)
                                            .clip(CircleShape)
                                    )
                                    Text(
                                        character.name,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = TextStyle(color = Color.White),
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }

                            }
                            Spacer(modifier = Modifier.width(16.dp))
                        }
                        Divider()
                    }*/
                }
            }
        }
    } else {
        Text(vm.errorMessage)
    }
}


@Composable
fun Gryffindor(navController: NavHostController, vm : CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        Column(modifier = Modifier.padding(16.dp)) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.gryffindorCharacters.value) { character ->
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .clickable {
                                    navController.navigate("characterDetail/${character.id}") // Navigate to a new screen
                                },
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(0.dp, 0.dp, 16.dp, 0.dp)
                            ) {
                                Row ( modifier = Modifier.fillMaxHeight(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val image = rememberImagePainter(data = character.image)
                                    Image(
                                        painter = image,
                                        contentDescription = "Character Image",
                                        modifier = Modifier.size(50.dp)
                                    )
                                    Text(
                                        character.name,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }

                            }
                            Spacer(modifier = Modifier.width(16.dp))
                        }
                        Divider()
                    }
                }
            }
        }
    } else {
        Text(vm.errorMessage)
    }
}
@Composable
fun Ravenclaw(navController: NavHostController, vm : CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        Column(modifier = Modifier.padding(16.dp)) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.ravenclawCharacters.value) { character ->
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .clickable {
                                    navController.navigate("characterDetail/${character.id}") // Navigate to a new screen
                                },
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(0.dp, 0.dp, 16.dp, 0.dp)
                            ) {
                                Row ( modifier = Modifier.fillMaxHeight(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val image = rememberImagePainter(data = character.image)
                                    Image(
                                        painter = image,
                                        contentDescription = "Character Image",
                                        modifier = Modifier.size(50.dp)
                                    )
                                    Text(
                                        character.name,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }

                            }
                            Spacer(modifier = Modifier.width(16.dp))
                        }
                        Divider()
                    }
                }
            }
        }
    } else {
        Text(vm.errorMessage)
    }
}

@Composable
fun Hufflepuff(navController: NavHostController, vm : CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        Column(modifier = Modifier.padding(16.dp)) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.hufflepuffCharacters.value) { character ->
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .clickable {
                                    navController.navigate("characterDetail/${character.id}") // Navigate to a new screen
                                },
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(0.dp, 0.dp, 16.dp, 0.dp)
                            ) {
                                Row ( modifier = Modifier.fillMaxHeight(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val image = rememberImagePainter(data = character.image)
                                    Image(
                                        painter = image,
                                        contentDescription = "Character Image",
                                        modifier = Modifier.size(50.dp)
                                    )
                                    Text(
                                        character.name,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }

                            }
                            Spacer(modifier = Modifier.width(16.dp))
                        }
                        Divider()
                    }
                }
            }
        }
    } else {
        Text(vm.errorMessage)
    }
}

@Composable
fun Favorite(navController: NavHostController, vm : CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        Column(modifier = Modifier.padding(26.dp)) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.favoriteCharacters.value) { character ->
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(26.dp)
                                .clickable {
                                    navController.navigate("characterDetail/${character.id}") // Navigate to a new screen
                                },
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(0.dp, 0.dp, 16.dp, 0.dp)
                            ) {
                                val image = rememberImagePainter(data = character.image)
                                Image(
                                    painter = image,
                                    contentDescription = "Character Image",
                                    modifier = Modifier.size(50.dp)
                                )
                                Text(
                                    character.name,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(26.dp))
                        }
                        Divider()
                    }
                }
            }
        }
    } else {
        Text(vm.errorMessage)
    }
}

@Composable
fun Settings(navController: NavHostController) {
    // Modifier pour aligner le texte au centre de l'écran
    val modifier = Modifier
        .fillMaxSize()
        .wrapContentSize(Alignment.Center)
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Composant Text avec l'alignement spécifié
        Text(
            text = "Settings",
            modifier = modifier,
            textAlign = TextAlign.Center, // Vous pouvez changer l'alignement ici
            fontSize = 24.sp,
            color = Color.Black
        )
    }
}