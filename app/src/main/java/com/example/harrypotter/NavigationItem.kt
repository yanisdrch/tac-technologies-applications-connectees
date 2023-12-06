package com.example.harrypotter

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavigationItem(val label: String, val icon: ImageVector) {

    object Home : NavigationItem("Home", Icons.Filled.Home)
    object Slytherin : NavigationItem("Slytherin", Icons.Filled.Home)
    object Gryffindor : NavigationItem("Gryffindor", Icons.Filled.Home)
    object Ravenclaw : NavigationItem("Ravenclaw", Icons.Filled.Home)
    object Hufflepuff : NavigationItem("Hufflepuff", Icons.Filled.Home)
    object Menu : NavigationItem("Menu", Icons.Default.Menu)
    object DateRange : NavigationItem("Date", Icons.Filled.DateRange)
    object Share : NavigationItem("Partager", Icons.Filled.Share)
    object Favorite : NavigationItem("Favorite", Icons.Filled.Favorite)
    object Settings : NavigationItem("Settings", Icons.Filled.Settings)


}
