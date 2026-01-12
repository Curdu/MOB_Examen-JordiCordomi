package com.curdu.mob_examen_jordicordomi.c_models.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Incidence")
data class Incidencia(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id : Long,

    @ColumnInfo(name = "alumn_name")
    var nomAlumne : String,

    @ColumnInfo(name = "reason")
    var rao: String,

    @ColumnInfo(name = "seriousness")
    var gravetat: String
)
