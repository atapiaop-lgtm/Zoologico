package com.example.zoologico.data.remote.model

import com.example.zoologico.data.local.entity.AnimalEntity

data class AnimalDto(
    val id: Int,
    val nombre: String,
    val especie: String,
    val habitat: String,
    val dieta: String,
    val imagen: String
) {
    fun toEntity() = AnimalEntity(
        id, nombre, especie, habitat, dieta, imagen
    )
}