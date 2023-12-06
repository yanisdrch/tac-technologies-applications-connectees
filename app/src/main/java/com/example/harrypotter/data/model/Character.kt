package com.example.harrypotter.data.model

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import com.example.harrypotter.Utils.Companion.CHARACTER_TABLE
import com.example.harrypotter.Wand

@Entity(tableName = CHARACTER_TABLE)
data class Character(
    @PrimaryKey(autoGenerate = true)
    /*
    @Ignore val actor: String,
    @Ignore val alive: Boolean,
    @Ignore val alternateActors: List<String>,
    @Ignore val alternateNames: List<String>,
    @Ignore val ancestry: String,
    @Ignore val dateOfBirth: String?,
    @Ignore val eyeColour: String,
    @Ignore val gender: String,
    @Ignore val hairColour: String,
    @Ignore val hogwartsStaff: Boolean,
    @Ignore val hogwartsStudent: Boolean,
    @Ignore val house: String,
    @Ignore val image: String,
       @Ignore val patronus: String,
    @Ignore val species: String,
    @Ignore val wand: Wand,
    @Ignore val wizard: Boolean,
    @Ignore val yearOfBirth: Int?
    */
    val idPrim : Int,
    val id: String,
    val name: String

)
