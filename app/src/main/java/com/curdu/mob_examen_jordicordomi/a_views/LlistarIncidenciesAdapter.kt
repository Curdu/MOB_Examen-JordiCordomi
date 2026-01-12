package com.curdu.mob_examen_jordicordomi.a_views

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.curdu.mob_examen_jordicordomi.c_models.entities.Incidencia
import com.curdu.mob_examen_jordicordomi.databinding.CardIncidenciaBinding

class LlistarIncidenciesAdapter(var context: Context,var incidences : List<Incidencia>) :

    RecyclerView.Adapter<LlistarIncidenciesAdapter.IncidencesViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): IncidencesViewHolder {
        val binding = CardIncidenciaBinding.inflate(LayoutInflater.from(context), parent, false)
        return IncidencesViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: IncidencesViewHolder,
        position: Int
    ) {
        val incidencia = incidences[position]
        holder.nom.text = incidencia.nomAlumne
        holder.rao.text = incidencia.rao
        holder.gravetat.text = incidencia.gravetat

    }

    override fun getItemCount(): Int {
        return incidences.size
    }


    inner class IncidencesViewHolder(view: CardIncidenciaBinding) : RecyclerView.ViewHolder(view.root){

        var nom = view.nomIncidienciaCardText
        var rao = view.raoIncidenciaCardText
        var gravetat = view.gravetatIncidenciaCardText

    }
}