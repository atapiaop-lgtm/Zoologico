package com.example.zoologico.utils

import android.content.Context
import com.example.zoologico.data.local.database.AppDatabase
import com.example.zoologico.data.remote.RetrofitInstance
import com.example.zoologico.data.repository.AnimalRepository

object AppModule {

    fun provideRepository(context: Context): AnimalRepository {
        val db = AppDatabase.getDatabase(context)
        val dao = db.animalDao()
        val api = RetrofitInstance.api

        return AnimalRepository(api, dao)
    }
}