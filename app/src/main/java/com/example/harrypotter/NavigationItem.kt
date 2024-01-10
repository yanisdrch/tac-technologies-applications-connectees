package com.example.harrypotter

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.*


sealed class NavigationItem(
    val label: String,
    private val iconVector: ImageVector? = null,
    @DrawableRes private val iconResId: Int? = null
) {

    val icon: ImageVector
        @Composable get() = (iconResId?.let { resId ->
            ImageVector.vectorResource(resId)
        } ?: iconVector)!!

    object All : NavigationItem("All", iconResId = R.drawable.icon_harry_potter)
    object Slytherin : NavigationItem("Slytherin", iconResId = R.drawable.icon_serpentard)
    object Gryffindor : NavigationItem("Gryffindor", iconResId = R.drawable.icon_gryffondor)
    object Ravenclaw : NavigationItem("Ravenclaw", iconResId = R.drawable.icon_serdaigle)
    object Hufflepuff : NavigationItem("Hufflepuff", iconResId = R.drawable.icon_poufsouffle)
    object Menu : NavigationItem("Menu", Icons.Default.Menu)
    object List : NavigationItem("List", Icons.Filled.List)
    object Grid : NavigationItem("Grid", Icons.Filled.MoreVert)
    object Favorite : NavigationItem("Favorite", Icons.Filled.Favorite)
    object CharacterDetails : NavigationItem("CharacterDetails")


}