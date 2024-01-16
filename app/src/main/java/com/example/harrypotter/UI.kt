@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.harrypotter

import coil.compose.rememberImagePainter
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.compose.material3.ListItemDefaults
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import com.example.harrypotter.data.model.Character
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.withStyle
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun All(navController: NavHostController, vm: CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        if(vm.isDefaultListView.value) {
            Column(
                modifier = Modifier
                    .padding(0.dp, 65.dp, 0.dp, 65.dp)
                    .background(Color(0xFF372e29))
            ) {
                LazyColumn(modifier = Modifier.fillMaxHeight()) {
                    items(vm.characters.value.sortedByDescending { it.image }) { character ->
                        val imagePainter =
                            if (character.image != "") rememberImagePainter(data = character.image) else painterResource(
                                R.drawable.anonymat
                            )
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
        } else{
            val configuration = LocalConfiguration.current
            val screenWidthDp = configuration.screenWidthDp
            val columns = screenWidthDp / 150

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier.fillMaxSize().padding(0.dp, 65.dp, 0.dp, 80.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {items(vm.characters.value.sortedByDescending { it.image }) { character ->
                val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                CharacterItemViewList2(
                    image = imagePainter,
                    textHeadColor = Color.White,
                    cardColor = Color(0xFF372e29),
                    navController = navController,
                    character = character,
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
fun CharacterItemViewList2(
    image: Painter,
    isNotFavoritePage : Boolean,
    textHeadColor: Color,
    cardColor: Color,
    navController: NavHostController,
    character: Character,
    viewModel: CharactersViewModel,
    ) {
    val coroutineScope = rememberCoroutineScope()
    Card(
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier
            .size(150.dp,205.dp)
            .padding(10.dp)
            .clickable {
                navController.navigate("characterDetail/${character.id}")
            }
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().background(cardColor)
        ) {
            Image(
                painter = image,
                contentDescription = character.name,
                modifier = Modifier
                    .size(120.dp)
                    .padding(top = 5.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Column (
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(start = 5.dp, top = 2.dp, end = 5.dp, bottom = 10.dp)
            ) {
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
                    Row(modifier = Modifier.padding(top = 5.dp)){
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

                Text(
                    text = character.name,
                    style = TextStyle(
                        fontSize = 25.sp,
                        fontFamily = FontFamily(Font(resId = R.font.harryp_font)),
                        color = textHeadColor
                    ),
                    textAlign = TextAlign.Center ,
                    modifier = Modifier.padding(bottom = 0.dp)
                )
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterItemViewList(
    image: Painter,
    isNotFavoritePage : Boolean,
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
fun Slytherin(navController: NavHostController, vm: CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        if (vm.isDefaultListView.value){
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
            val configuration = LocalConfiguration.current
            val screenWidthDp = configuration.screenWidthDp
            val columns = screenWidthDp / 150

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier.fillMaxSize().padding(0.dp, 65.dp, 0.dp, 80.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {items(vm.slytherinCharacters.value.sortedByDescending { it.image }) { character ->
                val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                CharacterItemViewList2(
                    image = imagePainter,
                    textHeadColor = Color.White,
                    cardColor = Color(0xFF1a472a),
                    navController = navController,
                    character = character,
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
fun Gryffindor(navController: NavHostController, vm: CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        if (vm.isDefaultListView.value){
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
            val configuration = LocalConfiguration.current
            val screenWidthDp = configuration.screenWidthDp
            val columns = screenWidthDp / 150

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier.fillMaxSize().padding(0.dp, 65.dp, 0.dp, 80.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {items(vm.gryffindorCharacters.value.sortedByDescending { it.image }) { character ->
                val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                CharacterItemViewList2(
                    image = imagePainter,
                    textHeadColor = Color.White,
                    cardColor = Color(0xFF740001),
                    navController = navController,
                    character = character,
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
fun Ravenclaw(navController: NavHostController, vm: CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        if (vm.isDefaultListView.value){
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
            val configuration = LocalConfiguration.current
            val screenWidthDp = configuration.screenWidthDp
            val columns = screenWidthDp / 150

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier.fillMaxSize().padding(0.dp, 65.dp, 0.dp, 80.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {items(vm.ravenclawCharacters.value.sortedByDescending { it.image }) { character ->
                val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                CharacterItemViewList2(
                    image = imagePainter,
                    textHeadColor = Color.White,
                    cardColor = Color(0xFF0e1a40),
                    navController = navController,
                    character = character,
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
fun Hufflepuff(navController: NavHostController, vm: CharactersViewModel) {
    if (vm.errorMessage.isEmpty()) {
        if (vm.isDefaultListView.value){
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
            val configuration = LocalConfiguration.current
            val screenWidthDp = configuration.screenWidthDp
            val columns = screenWidthDp / 150

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier.fillMaxSize().padding(0.dp, 65.dp, 0.dp, 80.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {items(vm.hufflepuffCharacters.value.sortedByDescending { it.image }) { character ->
                val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                CharacterItemViewList2(
                    image = imagePainter,
                    textHeadColor = Color.White,
                    cardColor = Color(0xFFecb939),
                    navController = navController,
                    character = character,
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
        if (vm.isDefaultListView.value){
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
            val configuration = LocalConfiguration.current
            val screenWidthDp = configuration.screenWidthDp
            val columns = screenWidthDp / 150

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier.fillMaxSize().padding(0.dp, 65.dp, 0.dp, 80.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {items(vm.favoriteCharacters.value.sortedByDescending { it.image }) { character ->
                val imagePainter = if (character.image != "") rememberImagePainter(data = character.image) else painterResource(R.drawable.anonymat)
                CharacterItemViewList2(
                    image = imagePainter,
                    textHeadColor = Color.Black,
                    cardColor = Color(0xFFFFFFFF),
                    navController = navController,
                    character = character,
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
// affiché lorsque l'utilisateur appuie sur un personnage pour en avoir la description
fun CharacterDetails(navController: NavController, vm: CharactersViewModel, showDisplayButton: MutableState<Boolean>) {
    val character by vm.selectedCharacter.collectAsState(null)
    val coroutineScope = rememberCoroutineScope()
    var colorFav by remember { mutableStateOf(Color.White) }
    var colorLike by remember { mutableStateOf(Color.White) }
    var isFavorite by remember { mutableStateOf(false) }
    var isLiked by remember { mutableStateOf(false) }

    DisposableEffect(key1 = character) {
        showDisplayButton.value = false

        onDispose {
            showDisplayButton.value = true
        }
    }
    LaunchedEffect(character) {
        coroutineScope.launch {
            if (character != null) {
                isFavorite = vm.isFavorite(character!!)
                isLiked = vm.isLiked(character!!)
                colorFav = if (vm.isFavorite(character!!)) Color.Red else Color.White
                colorLike = if (vm.isLiked(character!!)) Color.Blue else Color.White
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Character Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },

        content = { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF1D1D1D))
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState()),
                contentAlignment = Alignment.Center
            ) {
                if (character == null) {
                    CircularProgressIndicator() // Show a loading spinner
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(top = 2.dp, bottom = 100.dp)
                    ) {
                        // Add the character image
                        val imagePainter = if (character?.image != "") rememberImagePainter(data = character?.image) else painterResource(R.drawable.anonymat)
                        Image(
                            painter = imagePainter,
                            contentDescription = "Character Image",
                            modifier = Modifier.size(200.dp).padding(top = 2.dp)
                        )
                        Row {
                            InteractionButton(
                                isActivated = isFavorite,
                                onActivate = {
                                    coroutineScope.launch {
                                        vm.addFavorite(character!!)
                                        isFavorite = true
                                        colorFav = Color.Red
                                    }
                                },
                                onDeactivate = {
                                    coroutineScope.launch {
                                        vm.deleteFavorite(character!!)
                                        isFavorite = false
                                        colorFav = Color.White
                                    }
                                },
                                icon = Icons.Filled.Favorite,
                                activeColor = Color.Red
                            )
                            InteractionButton(
                                isActivated = isLiked,
                                onActivate = {
                                    coroutineScope.launch {
                                        vm.addLike(character!!)
                                        isLiked = true
                                        colorLike = Color.Blue
                                    }
                                },
                                onDeactivate = {
                                    coroutineScope.launch {
                                        vm.removeLike(character!!)
                                        isLiked = false
                                        colorLike = Color.White
                                    }
                                },
                                icon = Icons.Filled.ThumbUp,
                                activeColor = Color.Blue
                            )
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxSize()

                        ) {
                            Text(
                                text = "${character?.name ?: "unknown"}",
                                style = TextStyle(
                                    fontSize = 40.sp,
                                    fontFamily = FontFamily(Font(resId = R.font.harryp_font)),
                                    color = Color.White
                                ),
                                modifier = Modifier
                                    .padding(8.dp)
                                    .fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )
                            AnnotatedText("Actor", character?.actor)
                            AnnotatedText("Gender", character?.gender)
                            AnnotatedText("Species", character?.species)
                            AnnotatedText("House", character?.house)
                            AnnotatedText("Date of birth", character?.dateOfBirth)
                            AnnotatedText("Eye colour", character?.eyeColour)
                        }
                    }
                }
            }
        }
    )
}

@Composable
// la description d'un personnage
fun AnnotatedText(label: String, value: String?) {
    val text = buildAnnotatedString {
        withStyle(style = SpanStyle(color = Color.White, fontFamily = FontFamily(Font(resId = R.font.roboto_italic)))) {
            append("$label: ")
        }
        withStyle(style = SpanStyle(color = Color.LightGray, fontFamily = FontFamily(Font(resId = R.font.roboto_black)))) {
            append(if (value.isNullOrBlank()) "unknown" else value)
        }
    }
    Text(
        text = text,
        color = Color.White,
        modifier = Modifier
            .padding(5.dp)
            .fillMaxWidth(),
        textAlign = TextAlign.Center
    )
}

@Composable
// les boutons like et favorite depuis la description d'un personnage
fun InteractionButton(
    isActivated: Boolean,
    onActivate: suspend () -> Unit,
    onDeactivate: suspend () -> Unit,
    icon: ImageVector,
    activeColor: Color,
    inactiveColor: Color = Color.White
) {
    val coroutineScope = rememberCoroutineScope()
    IconButton(
        onClick = {
            coroutineScope.launch {
                if (isActivated) {
                    onDeactivate()
                } else {
                    onActivate()
                }
            }
        }
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (isActivated) activeColor else inactiveColor
        )
    }
}