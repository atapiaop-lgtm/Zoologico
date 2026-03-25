package com.example.zoologico

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import com.example.zoologico.data.local.entity.AnimalEntity
import com.example.zoologico.data.repository.AnimalRepository
import com.example.zoologico.ui.animal_list.AnimalListViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.*
import org.mockito.Mockito.*

@OptIn(ExperimentalCoroutinesApi::class)
class AnimalListViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var repository: AnimalRepository
    private lateinit var viewModel: AnimalListViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = mock(AnimalRepository::class.java)
        viewModel = AnimalListViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadAnimals should update LiveData with AnimalEntity list`() = runTest {

        // Given
        val fakeList = listOf(
            AnimalEntity(
                id = 1,
                nombre = "León",
                especie = "Mamífero",
                habitat = "Sabana",
                dieta = "Carnívoro",
                imagen = "url_leon"
            ),
            AnimalEntity(
                id = 2,
                nombre = "Tigre",
                especie = "Mamífero",
                habitat = "Selva",
                dieta = "Carnívoro",
                imagen = "url_tigre"
            )
        )

        `when`(repository.getAnimals()).thenReturn(fakeList)

        val observer = mock(Observer::class.java) as Observer<List<AnimalEntity>>
        viewModel.animals.observeForever(observer)

        // When
        viewModel.loadAnimals()
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        verify(observer).onChanged(fakeList)
    }
}