package com.curdu.mob_examen_jordicordomi.c_models.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.curdu.mob_examen_jordicordomi.c_models.entities.Incidencia

@Dao
interface IncidenciaDAO {

    @Query(value = "SELECT * FROM Incidence ORDER BY alumn_name")
    fun getAllIncidences(): LiveData<List<Incidencia>>

    @Query(value = "SELECT * FROM Incidence WHERE alumn_name = :name ORDER BY alumn_name")
    fun getByAlumnName(name: String): LiveData<List<Incidencia>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    fun addIncidence(incidencia: Incidencia)
}