package com.example.zoologico.data.remote.api

import com.example.zoologico.data.remote.model.AnimalDetailDto
import com.example.zoologico.data.remote.model.AnimalDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ZooApi {

    @GET("es/animales")
    suspend fun getAnimals(): List<AnimalDto>

    @GET("es/animales/{id}")
    suspend fun getAnimalDetail(@Path("id") id: Int): AnimalDetailDto
}