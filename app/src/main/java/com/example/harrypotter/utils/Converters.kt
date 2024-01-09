package com.example.harrypotter.utils

import androidx.room.TypeConverter
import com.example.harrypotter.data.model.Wand
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    @TypeConverter
    fun fromString(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return Gson().fromJson(value, listType)
    }

    @TypeConverter
    fun fromList(list: List<String>): String {
        val gson = Gson()
        return gson.toJson(list)
    }
    @TypeConverter
    fun fromStringToWand(value: String): Wand {
        val type = object : TypeToken<Wand>() {}.type
        return Gson().fromJson(value, type)
    }

    @TypeConverter
    fun fromWandToString(wand: Wand): String {
        return Gson().toJson(wand)
    }
}