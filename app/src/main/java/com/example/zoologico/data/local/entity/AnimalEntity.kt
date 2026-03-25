package com.example.zoologico.data.local.entity


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "animals")
data class AnimalEntity(
    @PrimaryKey val id: Int,
    val nombre: String,
    val especie: String,
    val habitat: String,
    val dieta: String,
    val imagen: String
)