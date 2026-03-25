package com.example.zoologico.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.zoologico.data.local.dao.AnimalDao
import com.example.zoologico.data.local.entity.AnimalEntity

@Database(
    entities = [AnimalEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun animalDao(): AnimalDao

    companion object {
        fun getDatabase(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "zoologico_db"
            ).build()
        }
    }
}