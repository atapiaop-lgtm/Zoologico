package com.example.zoologico.ui.animal_detail

import androidx.lifecycle.*
import com.example.zoologico.data.remote.model.AnimalDetailDto
import com.example.zoologico.data.repository.AnimalRepository
import kotlinx.coroutines.launch

class AnimalDetailViewModel(
    private val repository: AnimalRepository
) : ViewModel() {

    private val _animal = MutableLiveData<AnimalDetailDto>()
    val animal: LiveData<AnimalDetailDto> = _animal

    fun loadDetail(id: Int) {
        viewModelScope.launch {
            _animal.value = repository.getAnimalDetail(id)
        }
    }
}