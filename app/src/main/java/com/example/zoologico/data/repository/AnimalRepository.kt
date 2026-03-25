package com.example.zoologico.data.repository

import com.example.zoologico.data.local.dao.AnimalDao
import com.example.zoologico.data.local.entity.AnimalEntity
import com.example.zoologico.data.remote.api.ZooApi

class AnimalRepository(
    private val api: ZooApi,
    private val dao: AnimalDao
) {

    suspend fun getAnimals(): List<AnimalEntity> {
        return try {
            val remote = api.getAnimals()
            val entities = remote.map { it.toEntity() }
            dao.insertAll(entities)
            entities
        } catch (e: Exception) {
            dao.getAllAnimals()
        }
    }

    suspend fun getAnimalDetail(id: Int) =
        api.getAnimalDetail(id)
}