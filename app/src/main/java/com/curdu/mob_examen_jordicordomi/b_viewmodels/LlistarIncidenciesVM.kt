package com.curdu.mob_examen_jordicordomi.b_viewmodels

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.curdu.mob_examen_jordicordomi.c_models.entities.Incidencia
import com.curdu.mob_examen_jordicordomi.c_models.room.repositoris.IncidenciaRepositori

class LlistarIncidenciesVM : ViewModel(){

    private var _incidencies : LiveData<List<Incidencia>>? = MutableLiveData(mutableListOf())
    val incidencies : LiveData<List<Incidencia>>?
        get() = _incidencies

    fun llistarTotesIncidencies(context: Context){
        _incidencies = IncidenciaRepositori.getAllIncidencies(context)
    }

    fun llistarPerNomIncidencies(context: Context , nom: String) {
        Log.i("Incidencies", "Nom enviat: $nom")
        _incidencies = IncidenciaRepositori.getByAlumneNom(context, nom)
        _incidencies?.value?.forEach { incidencia ->   Log.println(Log.INFO, "Incidencies", incidencia.gravetat)}

    }
}