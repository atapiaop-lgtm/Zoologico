package com.example.zoologico.ui.animal_detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.example.zoologico.R
import com.example.zoologico.databinding.FragmentAnimalDetailBinding
import com.example.zoologico.ui.ViewModelFactory
import com.example.zoologico.utils.AppModule

class AnimalDetailFragment : Fragment(R.layout.fragment_animal_detail) {

    private lateinit var binding: FragmentAnimalDetailBinding
    private lateinit var viewModel: AnimalDetailViewModel
    private var animalName: String = ""

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentAnimalDetailBinding.bind(view)

        val id = arguments?.getInt("id") ?: return

        val repository = AppModule.provideRepository(requireContext())

        viewModel = ViewModelProvider(
            this,
            ViewModelFactory(repository)
        )[AnimalDetailViewModel::class.java]

        viewModel.animal.observe(viewLifecycleOwner) {
            bindData(it)
        }

        viewModel.loadDetail(id)
    }

    private fun bindData(animal: com.example.zoologico.data.remote.model.AnimalDetailDto) {

        animalName = animal.nombre

        binding.imgAnimal.load(animal.imagen)
        binding.txtNombre.text = animal.nombre
        binding.txtDescripcion.text = animal.descripcion

        binding.txtEstado.text = "Estado: ${animal.estadoDeConservacion}"
        binding.txtVida.text = "Vida: ${animal.esperanzaDeVida}"
        binding.txtPeso.text = "Peso: ${animal.pesoPromedio}"
        binding.txtAltura.text = "Altura: ${animal.alturaPromedio}"

        fillList(binding.containerDatos, animal.datosCuriosos)
        fillList(binding.containerComidas, animal.comidasFavoritas)
        fillList(binding.containerPredadores, animal.predadoresNaturales)

        setupEmailButton()
    }

    private fun fillList(container: android.widget.LinearLayout, list: List<String>) {
        container.removeAllViews()

        list.forEach {
            val textView = TextView(requireContext())
            textView.text = "• $it"
            container.addView(textView)
        }
    }

    private fun setupEmailButton() {
        binding.btnEmail.setOnClickListener {

            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:info@tuzoologico.com")
                putExtra(Intent.EXTRA_SUBJECT, "Información sobre: $animalName")
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Solicito más información sobre zoológicos en Chile que tengan un $animalName. Me gustaría visitarlo con mi familia."
                )
            }

            startActivity(intent)
        }
    }
}