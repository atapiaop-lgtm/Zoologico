package com.example.zoologico.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.zoologico.data.repository.AnimalRepository
import com.example.zoologico.ui.animal_detail.AnimalDetailViewModel
import com.example.zoologico.ui.animal_list.AnimalListViewModel

class ViewModelFactory(
    private val repository: AnimalRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return when {

            modelClass.isAssignableFrom(AnimalListViewModel::class.java) -> {
                AnimalListViewModel(repository) as T
            }

            modelClass.isAssignableFrom(AnimalDetailViewModel::class.java) -> {
                AnimalDetailViewModel(repository) as T
            }

            else -> {
                throw IllegalArgumentException("Unknown ViewModel")
            }
        }
    }
}