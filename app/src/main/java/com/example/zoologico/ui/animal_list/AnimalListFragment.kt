package com.example.zoologico.ui.animal_list

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zoologico.R
import com.example.zoologico.databinding.FragmentAnimalListBinding
import com.example.zoologico.ui.ViewModelFactory
import com.example.zoologico.utils.AppModule

class AnimalListFragment : Fragment(R.layout.fragment_animal_list) {

    private lateinit var binding: FragmentAnimalListBinding
    private lateinit var viewModel: AnimalListViewModel
    private lateinit var adapter: AnimalAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentAnimalListBinding.bind(view)

        val repository = AppModule.provideRepository(requireContext())

        viewModel = ViewModelProvider(
            this,
            ViewModelFactory(repository)
        )[AnimalListViewModel::class.java]

        setupRecycler()

        viewModel.animals.observe(viewLifecycleOwner) {
            adapter.updateList(it)
        }

        viewModel.loadAnimals()
    }

    private fun setupRecycler() {
        adapter = AnimalAdapter(emptyList()) { animal ->
            navigateToDetail(animal.id)
        }

        binding.recyclerAnimals.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerAnimals.adapter = adapter
    }

    private fun navigateToDetail(id: Int) {
        val bundle = Bundle().apply {
            putInt("id", id)
        }

        findNavController().navigate(
            R.id.animalDetailFragment,
            bundle
        )
    }
}