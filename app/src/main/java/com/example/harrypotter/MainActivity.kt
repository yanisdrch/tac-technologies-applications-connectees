package com.example.harrypotter

import android.os.Bundle
import android.util.Log
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ThumbUp
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.graphics.Color
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberImagePainter
import com.example.harrypotter.ui.theme.HarrypotterTheme
import kotlinx.coroutines.launch
import com.example.harrypotter.data.model.Character

class MainActivity : ComponentActivity() {

    val vm: CharactersViewModel by viewModels {
        CharactersViewModel.CharactersViewModelFactory((application as CharacterApplication).repository)
    }
    var shouldExitApp = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HarrypotterTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CharactersView(vm = vm, shouldExitApp = shouldExitApp)
                }
            }
        }
    }
}

private fun prepareNavigationDrawerItems(): List<NavigationItem> = listOf(
    NavigationItem.All,
    NavigationItem.Favorite,
    //NavigationItem.Settings
)


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersView(
    vm: CharactersViewModel,
    modifier: Modifier = Modifier,
    startDestination: String = "all",
    shouldExitApp: Boolean,
    navController: NavHostController = rememberNavController(),
) {
    // on affiche ou non la boite de dialogue pour la date en utilisant un State
    val dateDialogState = remember { mutableStateOf(false) }

    // on mémorise l'état du menu (ouvert ou fermé)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    // liste des éléments du menu glissant
    val drawerItemList = prepareNavigationDrawerItems()

    // on se rappelle de l'élément sélectionné dans le menu glissant
    val selectedItem = remember { mutableStateOf(drawerItemList[0]) }

    // on a besoin d'un contexte pour afficher des toasts
    val contextForToast = LocalContext.current.applicationContext

    // on o besoin de connaître l'état de la zone d'affichage des snackbars
    val snackbarHostState = remember { SnackbarHostState() }

    // scope des coroutines pour lancer l'affichage de toast par exemple
    val coroutineScope = rememberCoroutineScope()

    // petit compteur juste pour affichage dans les snackbars
    var clickCount by remember { mutableStateOf(0) }

    // Contexte pour sortir de l'application (entre autres)
    val context = LocalContext.current

    BackHandler(enabled = shouldExitApp, onBack = {
        if (shouldExitApp) {
            // Si shouldExitApp est vrai, quittez l'application
            (context as? Activity)?.finish()
        } else {
            // Sinon, retournez à l'écran précédent
            navController.popBackStack()
        }
    })

    // Le menu glissant
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            // contenu du menu glissant
            ModalDrawerSheet {
                Spacer(Modifier.height(12.dp))
                drawerItemList.forEach { item ->
                    // un élément du menu glissant
                    NavigationDrawerItem(
                        icon = { Icon(imageVector = item.icon, contentDescription = null) },
                        label = { Text(text = item.label) },
                        selected = (item == selectedItem.value),
                        onClick = {
                            coroutineScope.launch {
                                Toast.makeText(contextForToast, item.label, Toast.LENGTH_SHORT)
                                    .show()
                                drawerState.close()
                            }
                            when (item) {
                                NavigationItem.All -> navController.navigate("all")

                                NavigationItem.DateRange -> TODO()
                                NavigationItem.Menu -> TODO()
                                NavigationItem.Share -> TODO()
                                NavigationItem.Slytherin -> TODO()
                                NavigationItem.Gryffindor -> TODO()
                                NavigationItem.Ravenclaw -> TODO()
                                NavigationItem.Hufflepuff -> TODO()

                                NavigationItem.Favorite -> navController.navigate("favorite")
                                {
                                    popUpTo("all") {
                                        inclusive = true
                                    }
                                }

                                /*NavigationItem.Settings -> navController.navigate("settings")
                                {
                                    popUpTo("all") {
                                        inclusive = true
                                    }
                                }*/
                            }
                            selectedItem.value = item
                        },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        }
    )
    {
        Scaffold(
            topBar = {
                MyTopAppBar(contextForToast, dateDialogState) {
                    // comportement du bouton de menu
                    coroutineScope.launch {
                        drawerState.open()
                    }
                }
            },
            bottomBar = { MyBottomBar(contextForToast = contextForToast, navController = navController) }
        ) {
            NavHost(
                modifier = modifier,
                navController = navController,
                startDestination = startDestination
            ) {
                composable("all") {
                    All(navController, vm)
                }
                composable("favorite") {
                    Favorite(navController, vm)
                }
                /*
                composable("settings") {
                    Settings(navController)
                }
                */
                composable("slytherin") {
                    Slytherin(navController, vm)
                }
                composable("gryffindor") {
                    Gryffindor(navController, vm)
                }
                composable("ravenclaw") {
                    Ravenclaw(navController, vm)
                }
                composable("hufflepuff") {
                    Hufflepuff(navController, vm)
                }
                // add composable for characterDetail given the id
                composable("characterDetail/{id}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")
                    vm.getCharacter(id!!)
                    CharacterDetails(navController, vm)
                }
            }
        }
    }
    DateDialogScreen(dialogState = dateDialogState)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(context: Context, dialogState: MutableState<Boolean>, onNavIconClick: () -> Unit) {
    TopAppBar(
        title = { Text(text = "Harry Potter", style = TextStyle(fontSize = 44.sp, fontFamily = FontFamily(Font(resId = R.font.harryp_font)))) },
        modifier = Modifier,
        navigationIcon = {
            IconButton(
                onClick = {
                    onNavIconClick()
                }
            ) {
                Icon(
                    imageVector = NavigationItem.Menu.icon,
                    contentDescription = "Open Navigation Items"
                )
            }
        },
        actions = {
            IconButton(onClick = {
                Toast.makeText(context, "Choix de date", Toast.LENGTH_SHORT)
                    .show()
                dialogState.value = true
            }) {
                Icon(NavigationItem.DateRange.icon, contentDescription = "Localized description")
            }
            IconButton(onClick = {
                Toast.makeText(context, "Partager", Toast.LENGTH_SHORT)
                    .show()
            }) {
                Icon(NavigationItem.Share.icon, contentDescription = "Localized description")
            }
        }
    )
}

@Composable
fun MyBottomBar(contextForToast: Context, navController: NavHostController) {

    // on garde en mémoire le dernier item cliqué. Par défaut on ne veut rien de sélectionné.
    var selectedItem by remember { mutableStateOf(-1) }

    // liste des items de la barre
    val navigationItems = listOf(
        NavigationItem.Ravenclaw,
        NavigationItem.Gryffindor,
        NavigationItem.All,
        NavigationItem.Slytherin,
        NavigationItem.Hufflepuff
        )

    NavigationBar {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination

        navigationItems.forEachIndexed { index, item ->
            NavigationBarItem(
                icon = {
                    Image(item.icon, contentDescription = null)
                },
                label = { Text(item.label) },
//                    selected = selectedItem == index,
                selected = currentDestination?.hierarchy?.any { it.route == item.label } == true,
                onClick = {
                    navController.navigate(item.label) {
                        popUpTo("all") {
                            inclusive = true
                        }
                    }
                    selectedItem = index
                }
            )
        }
    }

}

@Composable
fun DateDialogScreen(dialogState: MutableState<Boolean>) {
    if (dialogState.value) {
        AlertDialog(
            onDismissRequest = { dialogState.value = false },
            title = { Text("Choisissez une date") },
            text = { Text("TODO : Afficher un calendirer") },
            confirmButton = {
                TextButton(content = { Text(text = "Valider") },
                    onClick = { dialogState.value = false }
                )
            },
            dismissButton = {
                TextButton(content = { Text(text = "Annuler") },
                    onClick = { dialogState.value = false }
                )
            }
        )
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetails(navController: NavController, vm: CharactersViewModel) {
    val character by vm.selectedCharacter.collectAsState(null)
    val coroutineScope = rememberCoroutineScope()
    var colorFav by remember { mutableStateOf(Color.White) }
    var colorLike by remember { mutableStateOf(Color.White) }

    LaunchedEffect(character) {
        coroutineScope.launch {
            if (character != null) {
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
                        .padding(paddingValues), // Apply the padding here
                    contentAlignment = Alignment.Center
                ) {
                if (character == null) {
                    CircularProgressIndicator() // Show a loading spinner
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        // Add the character image
                        val imagePainter = if (character?.image != "") rememberImagePainter(data = character?.image) else painterResource(R.drawable.anonymat)
                        Image(
                            painter = imagePainter,
                            contentDescription = "Character Image",
                            modifier = Modifier.size(200.dp).padding(top = 16.dp)
                        )
                        Row {
                            IconButton(
                                onClick = {
                                    coroutineScope.launch {
                                        if (vm.isFavorite(character!!)) {
                                            vm.deleteFavorite(character!!)
                                            colorFav = Color.White
                                        } else {
                                            vm.addFavorite(character!!)
                                            colorFav = Color.Red
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Favorite,
                                    contentDescription = null,
                                    //if isFavorite(character!!) Color.Red else Color.White
                                    tint = colorFav
                                )
                            }
                            IconButton(
                                onClick = {
                                    coroutineScope.launch {
                                        if (vm.isLiked(character!!)) {
                                            vm.removeLike(character!!)
                                            colorLike = Color.White
                                        } else {
                                            vm.addLike(character!!)
                                            colorLike = Color.Blue
                                        }
                                    }
                                }
                            ) {
                                Icon(imageVector = Icons.Filled.ThumbUp, contentDescription = null, tint = colorLike)
                            }
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(
                                text = "${character?.name ?: "unknown"}",
                                style = TextStyle(
                                    fontSize = 40.sp,
                                    fontFamily = FontFamily(Font(resId = R.font.harryp_font)),
                                    color = Color.White
                                ),
                                //color = Color.White,
                                modifier = Modifier
                                    .padding(8.dp)
                                    .align(Alignment.CenterHorizontally) // Centrer le texte horizontalement
                            )
                            val textActor = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = Color.White, fontFamily = FontFamily(Font(resId = R.font.roboto_italic)))) {
                                    append("Actor: ")
                                }
                                withStyle(style = SpanStyle(color = Color.LightGray, fontFamily = FontFamily(Font(resId = R.font.roboto_black)))) {
                                    append(if (character?.actor.isNullOrBlank()) "unknown" else character!!.actor)
                                }
                            }
                            Text(
                                text = textActor,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(5.dp)
                                    .align(Alignment.CenterHorizontally)
                            )
                            val textGender = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = Color.White, fontFamily = FontFamily(Font(resId = R.font.roboto_italic)))) {
                                    append("Gender: ")
                                }
                                withStyle(style = SpanStyle(color = Color.LightGray, fontFamily = FontFamily(Font(resId = R.font.roboto_black)))) {
                                    append(if (character?.gender.isNullOrBlank()) "unknown" else character!!.gender)
                                }
                            }
                            Text(
                                text = textGender,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(5.dp)
                                    .align(Alignment.CenterHorizontally)
                            )
                            val textSpecies = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = Color.White, fontFamily = FontFamily(Font(resId = R.font.roboto_italic)))) {
                                    append("Species: ")
                                }
                                withStyle(style = SpanStyle(color = Color.LightGray, fontFamily = FontFamily(Font(resId = R.font.roboto_black)))) {
                                    append(if (character?.species.isNullOrBlank()) "unknown" else character!!.species)
                                }
                            }
                            Text(
                                text = textSpecies,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(5.dp)
                                    .align(Alignment.CenterHorizontally)
                            )
                            val textHouse = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = Color.White, fontFamily = FontFamily(Font(resId = R.font.roboto_italic)))) {
                                    append("House: ")
                                }
                                withStyle(style = SpanStyle(color = Color.LightGray, fontFamily = FontFamily(Font(resId = R.font.roboto_black)))) {
                                    append(if (character?.house.isNullOrBlank()) "unknown" else character!!.house)
                                }
                            }
                            Text(
                                text = textHouse,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(5.dp)
                                    .align(Alignment.CenterHorizontally)
                            )
                            val textDate = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = Color.White, fontFamily = FontFamily(Font(resId = R.font.roboto_italic)))) {
                                    append("Date of birth: ")
                                }
                                withStyle(style = SpanStyle(color = Color.LightGray, fontFamily = FontFamily(Font(resId = R.font.roboto_black)))) {
                                    append(if (character?.dateOfBirth.isNullOrBlank()) "unknown" else character!!.dateOfBirth)
                                }
                            }
                            Text(
                                text = textDate,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(5.dp)
                                    .align(Alignment.CenterHorizontally)
                            )
                            val textEyeColour = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = Color.White, fontFamily = FontFamily(Font(resId = R.font.roboto_italic)))) {
                                    append("Eye colour: ")
                                }
                                withStyle(style = SpanStyle(color = Color.LightGray, fontFamily = FontFamily(Font(resId = R.font.roboto_black)))) {
                                    append(if (character?.eyeColour.isNullOrBlank()) "unknown" else character!!.eyeColour)
                                }
                            }
                            Text(
                                text = textEyeColour,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(5.dp)
                                    .align(Alignment.CenterHorizontally)
                            )

                        }

                        // Add the Like and Favorite buttons

                    }
                }
            }
        }
    )
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HarrypotterTheme {
        Greeting("Android")
    }
}
/*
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
                    val idCharacter: Long = vm.addCharacter(Character(id = "9e3f7ce4-b9a7-4244-b709-dae5c1qsdqd8", name = "Yanis D", idPrim = 1))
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
*/

