package com.example.harrypotter

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET

const val BASE_URL = "https://hp-api.onrender.com/"
// const val BASE_URL = "https://jsonplaceholder.typicode.com/"

val moshiBuilder = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(MoshiConverterFactory.create(moshiBuilder))
    .build()

interface CharactersAPIService {
    @GET("api/characters")
    suspend fun getCharacters(): List<com.example.harrypotter.data.model.Character>
}

object  APIService{
    val retrofitCharactersService : CharactersAPIService by lazy {
        retrofit.create(CharactersAPIService::class.java) }
}