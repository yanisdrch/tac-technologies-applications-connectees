package com.example.harrypotter.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.harrypotter.Utils.Companion.FAVORITE_TABLE
import com.example.harrypotter.Wand

@Entity(tableName = FAVORITE_TABLE)
data class Favorite(
    @PrimaryKey(autoGenerate = true)
    /*
    val actor: String,
    val alive: Boolean,
    val alternateActors: List<String>,
    val alternateNames: List<String>,
    val ancestry: String,
    val dateOfBirth: String?,
    val eyeColour: String,
    val gender: String,
    val hairColour: String,
    val hogwartsStaff: Boolean,
    val hogwartsStudent: Boolean,
    val house: String,
    val image: String,
    val patronus: String,
    val species: String,
    val wand: Wand,
    val wizard: Boolean,
    val yearOfBirth: Int?,
    */
    val idPrim : Int,
    val id: String,
    val name: String
)
