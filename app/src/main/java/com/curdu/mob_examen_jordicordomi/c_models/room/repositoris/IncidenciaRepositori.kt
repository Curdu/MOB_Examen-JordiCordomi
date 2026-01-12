package com.curdu.mob_examen_jordicordomi.c_models.room.repositoris

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import com.curdu.mob_examen_jordicordomi.c_models.entities.Incidencia
import com.curdu.mob_examen_jordicordomi.c_models.room.DatabaseConnection
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.launch


class IncidenciaRepositori {

    companion object {
        private var database: DatabaseConnection? = null

        private var incidencies : LiveData<List<Incidencia>>? = null
        fun inicialitzarBBDD(context: Context) {
            database = DatabaseConnection.getDatabase(context)
        }


        fun afetgirIncidencia(context: Context ,incidencia: Incidencia) {
            inicialitzarBBDD(context)
            CoroutineScope(IO).launch {
                database!!.incidenciaDao().addIncidence(incidencia)

            }
        }

        fun getAllIncidencies(context: Context): LiveData<List<Incidencia>>? {
            inicialitzarBBDD(context)
            CoroutineScope(IO).launch {
                incidencies = database!!.incidenciaDao().getAllIncidences()

            }

            return incidencies
        }

        fun getByAlumneNom(context: Context, nom : String): LiveData<List<Incidencia>>? {
            inicialitzarBBDD(context)
            Log.i("Incidencies", nom)

            CoroutineScope(IO).launch {
                incidencies = database!!.incidenciaDao().getByAlumnName(nom)
                incidencies?.value?.forEach { incidencia ->  Log.i("Incidencies", incidencia.toString())}

            }

            return incidencies
        }

    }
}