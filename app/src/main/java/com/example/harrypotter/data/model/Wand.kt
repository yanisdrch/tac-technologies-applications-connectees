package com.example.harrypotter.data.model


import com.squareup.moshi.Json

data class Wand(
    @Json(name = "core")
    val core: String,
    @Json(name = "length")
    val length: Double?,
    @Json(name = "wood")
    val wood: String
)