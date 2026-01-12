package com.curdu.mob_examen_jordicordomi.c_models.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.curdu.mob_examen_jordicordomi.c_models.entities.Incidencia
import com.curdu.mob_examen_jordicordomi.c_models.room.dao.IncidenciaDAO


@Database(
    entities = [Incidencia::class],
    version = 2,
    exportSchema = false
)
abstract class DatabaseConnection : RoomDatabase() {

    abstract fun incidenciaDao() : IncidenciaDAO

    companion object {

        @Volatile
        private var INSTANCE: DatabaseConnection? = null

        fun getDatabase(context: Context): DatabaseConnection {
            val instancia = INSTANCE
            if (instancia != null){
                return instancia
            }
            synchronized(this) {
                val instanceBD = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseConnection::class.java,
                    "incidences_database"
                )
                    //Recrea la BBDD en cas de migració (canviar el numero de versió)
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instanceBD

                return instanceBD
            }
        }
    }
}