package com.example.zoologico.ui.animal_list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.zoologico.data.local.entity.AnimalEntity
import com.example.zoologico.databinding.ItemAnimalBinding

class AnimalAdapter(
    private var list: List<AnimalEntity>,
    private val onClick: (AnimalEntity) -> Unit
) : RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {

    inner class AnimalViewHolder(val binding: ItemAnimalBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val binding = ItemAnimalBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AnimalViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        val animal = list[position]

        with(holder.binding) {
            txtNombre.text = animal.nombre
            txtEspecie.text = "Especie: ${animal.especie}"
            txtHabitat.text = "Hábitat: ${animal.habitat}"

            imgAnimal.load(animal.imagen)

            root.setOnClickListener {
                onClick(animal)
            }
        }
    }

    override fun getItemCount() = list.size

    fun updateList(newList: List<AnimalEntity>) {
        list = newList
        notifyDataSetChanged()
    }
}