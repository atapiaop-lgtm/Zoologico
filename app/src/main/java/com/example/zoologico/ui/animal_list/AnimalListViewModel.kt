package com.example.zoologico.ui.animal_list

import androidx.lifecycle.*
import com.example.zoologico.data.local.entity.AnimalEntity
import com.example.zoologico.data.repository.AnimalRepository
import kotlinx.coroutines.launch

class AnimalListViewModel(
    private val repository: AnimalRepository
) : ViewModel() {

    private val _animals = MutableLiveData<List<AnimalEntity>>()
    val animals: LiveData<List<AnimalEntity>> = _animals

    fun loadAnimals() {
        viewModelScope.launch {
            _animals.value = repository.getAnimals()
        }
    }
}