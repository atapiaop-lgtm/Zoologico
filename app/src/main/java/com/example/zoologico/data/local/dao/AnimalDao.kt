package com.example.zoologico.data.local.dao

import androidx.room.*
import com.example.zoologico.data.local.entity.AnimalEntity

@Dao
interface AnimalDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(animals: List<AnimalEntity>)

    @Query("SELECT * FROM animals")
    suspend fun getAllAnimals(): List<AnimalEntity>

    @Query("SELECT * FROM animals WHERE id = :id")
    suspend fun getAnimalById(id: Int): AnimalEntity
}