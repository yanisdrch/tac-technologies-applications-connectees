package com.example.harrypotter.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.harrypotter.Utils.Companion.CHARACTER_TABLE
import com.example.harrypotter.Wand

@Entity(tableName = CHARACTER_TABLE)
data class Character(
     val actor: String,
     val alive: Boolean,
     val alternateActors: List<String>? = emptyList(),
     val alternateNames: List<String>? = emptyList(),
     val ancestry: String,
     val dateOfBirth: String? = null,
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
    val yearOfBirth: Int? = null,
    @PrimaryKey
    val id: String,
    val name: String
)
