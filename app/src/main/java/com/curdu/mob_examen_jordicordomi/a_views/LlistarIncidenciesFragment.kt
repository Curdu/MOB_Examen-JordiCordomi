package com.curdu.mob_examen_jordicordomi.a_views

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.curdu.mob_examen_jordicordomi.R
import com.curdu.mob_examen_jordicordomi.b_viewmodels.LlistarIncidenciesVM
import com.curdu.mob_examen_jordicordomi.databinding.FragmentLlistarIncidenciesBinding

class LlistarIncidenciesFragment : Fragment() {


    private lateinit var binding : FragmentLlistarIncidenciesBinding
    private val llistarIncidenciesVM: LlistarIncidenciesVM by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        llistarIncidenciesVM.llistarTotesIncidencies(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = DataBindingUtil.inflate(inflater,
            R.layout.fragment_llistar_incidencies,
            container,
            false)

        llistarIncidenciesVM.llistarTotesIncidencies(requireContext())

        val recyclerView = binding.llistatIncidenciesRecyclerView
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.setHasFixedSize(true)

        llistarIncidenciesVM.incidencies?.observe(viewLifecycleOwner, Observer { incidencias ->
            val incidenciesAdapter = LlistarIncidenciesAdapter(requireContext(),incidencias)
            recyclerView.adapter = incidenciesAdapter

        })

        binding.buscadorIncidenciaButton.setOnClickListener {
            val nom = binding.buscadorNomAlumneEditText.text.toString()
            Log.i("Incidencies", "Nom enviat: $nom")
            llistarIncidenciesVM.llistarPerNomIncidencies(requireContext(), nom)

        }


        return binding.root
    }

}