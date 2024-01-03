@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.harrypotter

import android.util.Log
import coil.compose.rememberImagePainter
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import com.example.harrypotter.data.model.Character
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

@Composable
fun All(navController: NavHostController, vm : CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        Column(modifier = Modifier
            .padding(0.dp, 65.dp, 0.dp, 65.dp)
            .background(Color(0xFF372e29))) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.characters.value.sortedByDescending { it.image }) { character ->
                    val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                    CharacterItemViewList(
                        character = character,
                        image = imagePainter,
                        textHeadColor = Color.White,
                        textSupportingColor = Color.LightGray,
                        navController = navController,
                        viewModel = vm,
                        isNotFavoritePage = true,
                    )
                }
            }
        }
    } else {
        Text(vm.errorMessage)
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterItemViewList(
    image: Painter,
    isNotFavoritePage : Boolean,
    //onFollowButtonClick: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    textHeadColor: Color,
    textSupportingColor: Color,
    navController: NavHostController,
    character: Character,
    viewModel: CharactersViewModel,
) {
    val coroutineScope = rememberCoroutineScope()
    ListItem(
        leadingContent = { Image(
            painter = image,
            contentDescription = character.name,
            modifier = Modifier
                .size(90.dp)
                .clip(RoundedCornerShape(10.dp))
        )},
        headlineText = { Box {
            if (isNotFavoritePage) {
                Text(
                    text = character.name,
                    style = TextStyle(
                        fontSize = 30.sp,
                        fontFamily = FontFamily(Font(resId = R.font.harryp_font)),
                        color = Color.Black
                    ),
                    modifier = Modifier.offset(x = 1.dp, y = 1.dp)
                )
            }
            Text(
                text = character.name,
                style = TextStyle(
                    fontSize = 30.sp,
                    fontFamily = FontFamily(Font(resId = R.font.harryp_font)),
                    color = textHeadColor
                )
            )
        }},
        supportingText = { Box {
            if (isNotFavoritePage) {
                Text(
                    text = character.actor,
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontFamily = FontFamily(Font(resId = R.font.harryp_font)),
                        color = Color.Black
                    ),
                    modifier = Modifier.offset(x = 1.dp, y = 1.dp)
                )
            }
            Text(
                text = character.actor,
                style = TextStyle(
                    fontSize = 18.sp,
                    fontFamily = FontFamily(Font(resId = R.font.harryp_font)),
                    color = textSupportingColor
                )
            )
        } },
        trailingContent = {
            if (isNotFavoritePage) {
                var colorFav by remember { mutableStateOf(Color.White) }
                var colorLike by remember { mutableStateOf(Color.White) }
                LaunchedEffect(key1 = character) {
                    val favoriteCharacters = viewModel.getFavoriteCharacter()
                    val likeCharacters = viewModel.getLikeCharacter()
                    if (character in favoriteCharacters){
                        colorFav = Color.Red
                    }
                    if (character in likeCharacters){
                        colorLike = Color.Blue
                    }
                }
                Row(modifier = Modifier.padding(0.dp)){
                    IconButton(
                        modifier = Modifier.size(24.dp),
                        onClick = {
                            coroutineScope.launch {
                                if (viewModel.isLiked(character!!)) {
                                    viewModel.removeLike(character!!)
                                    colorLike = Color.White
                                } else {
                                    viewModel.addLike(character!!)
                                    colorLike = Color.Blue
                                }
                            }
                        }
                    ) {
                        Icon(imageVector = Icons.Filled.ThumbUp, contentDescription = null, tint = colorLike)
                    }
                    Spacer(modifier = Modifier.padding(5.dp))
                    IconButton(
                        modifier = Modifier.size(24.dp),
                        onClick = {
                            coroutineScope.launch {
                                if (viewModel.isFavorite(character!!)) {
                                    viewModel.deleteFavorite(character!!)
                                    colorFav = Color.White
                                } else {
                                    viewModel.addFavorite(character!!)
                                    colorFav = Color.Red
                                }
                            }
                        }
                    ) {
                        Icon(imageVector = Icons.Filled.Favorite, contentDescription = null, tint = colorFav)
                    }
                }

            }
        },
        colors = ListItemDefaults.colors(
            containerColor = Color.Transparent,
        ),
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                navController.navigate("characterDetail/${character.id}") // Navigate to a new screen
            }
    )
}
@Composable
fun Slytherin(navController: NavHostController, vm : CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        Column(modifier = Modifier
            .padding(0.dp, 65.dp, 0.dp, 65.dp)
            .background(Color(0xFF1a472a))) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.slytherinCharacters.value.sortedByDescending { it.image }) { character ->
                    val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                    CharacterItemViewList(
                        character = character,
                        image = imagePainter,
                        textHeadColor = Color.White,
                        textSupportingColor = Color.LightGray,
                        navController = navController,
                        viewModel = vm,
                        isNotFavoritePage = true,
                    )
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
        Column(modifier = Modifier
            .padding(0.dp, 65.dp, 0.dp, 65.dp)
            .background(Color(0xFF740001))) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.gryffindorCharacters.value.sortedByDescending { it.image }) { character ->
                    val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                    CharacterItemViewList(
                        character = character,
                        image = imagePainter,
                        textHeadColor = Color.White,
                        textSupportingColor = Color.LightGray,
                        navController = navController,
                        viewModel = vm,
                        isNotFavoritePage = true,
                    )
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
        Column(modifier = Modifier
            .padding(0.dp, 65.dp, 0.dp, 65.dp)
            .background(Color(0xFF0e1a40))) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.ravenclawCharacters.value.sortedByDescending { it.image }) { character ->
                    val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                    CharacterItemViewList(
                        character = character,
                        image = imagePainter,
                        textHeadColor = Color.White,
                        textSupportingColor = Color.LightGray,
                        navController = navController,
                        viewModel = vm,
                        isNotFavoritePage = true,
                    )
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
        Column(modifier = Modifier
            .padding(0.dp, 65.dp, 0.dp, 65.dp)
            .background(Color(0xFFecb939))) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.hufflepuffCharacters.value.sortedByDescending { it.image }) { character ->
                    val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                    CharacterItemViewList(
                        character = character,
                        image = imagePainter,
                        textHeadColor = Color.White,
                        textSupportingColor = Color.LightGray,
                        navController = navController,
                        viewModel = vm,
                        isNotFavoritePage = true,
                    )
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
        Column(modifier = Modifier
            .padding(0.dp, 65.dp, 0.dp, 65.dp)
            .background(Color(0xFFFFFFFF))) {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(vm.favoriteCharacters.value.sortedByDescending { it.image }) { character ->
                    val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                    CharacterItemViewList(
                        character = character,
                        image = imagePainter,
                        textHeadColor = Color.Black,
                        textSupportingColor = Color.DarkGray,
                        navController = navController,
                        viewModel = vm,
                        isNotFavoritePage = false,
                    )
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