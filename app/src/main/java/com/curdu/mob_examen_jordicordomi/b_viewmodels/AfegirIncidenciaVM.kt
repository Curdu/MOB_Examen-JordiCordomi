package com.curdu.mob_examen_jordicordomi.b_viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import com.curdu.mob_examen_jordicordomi.c_models.entities.Incidencia
import com.curdu.mob_examen_jordicordomi.c_models.room.repositoris.IncidenciaRepositori

class AfegirIncidenciaVM : ViewModel() {

    fun afegirIncidencia(context: Context, nomAlumne: String, rao : String, gravetat: String) {
        val incidencia = Incidencia(0, nomAlumne,rao,gravetat)
        IncidenciaRepositori.afetgirIncidencia(context, incidencia)
    }
}