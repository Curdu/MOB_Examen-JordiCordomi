package com.curdu.mob_examen_jordicordomi.a_views

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.viewModels
import com.curdu.mob_examen_jordicordomi.R
import com.curdu.mob_examen_jordicordomi.b_viewmodels.AfegirIncidenciaVM
import com.curdu.mob_examen_jordicordomi.databinding.FragmentAfegirIncidenciaBinding

class AfegirIncidenciaFragment : Fragment() {


    private lateinit var binding: FragmentAfegirIncidenciaBinding
    private val afegirIncidenciaVM : AfegirIncidenciaVM by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = DataBindingUtil.inflate(inflater,
            R.layout.fragment_afegir_incidencia,
            container,
            false)

        binding.afegirIncidenciaButton.setOnClickListener {
            val nom = binding.nomAlumneEditText.text.toString()
            val rao = binding.raoEditText.text.toString()
            val gravetat = binding.gravetatEditText.text.toString()

            afegirIncidenciaVM.afegirIncidencia(requireContext(), nom,rao,gravetat)
            Toast.makeText(requireContext(), "La incidència s'ha afegit correctament", Toast.LENGTH_LONG).show()
        }

        return binding.root
    }

}