package com.example.zoologico.data.remote.model

data class AnimalDetailDto(
    val id: Int,
    val nombre: String,
    val especie: String,
    val habitat: String,
    val dieta: String,
    val imagen: String,
    val descripcion: String,
    val estadoDeConservacion: String,
    val esperanzaDeVida: String,
    val pesoPromedio: String,
    val alturaPromedio: String,
    val datosCuriosos: List<String>,
    val comidasFavoritas: List<String>,
    val predadoresNaturales: List<String>
)
