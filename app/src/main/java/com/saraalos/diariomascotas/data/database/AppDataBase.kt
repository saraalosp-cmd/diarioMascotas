package com.saraalos.diariomascotas.data.database

import android.content.Context
import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.dao.MascotaDao

@Database(entities = [Mascota::class], version = 1, exportSchema = false)

@ColumnTypeConverters(Converters::class)

abstract class AppDataBase: RoomDatabase() {
    abstract fun mascotaDao(): MascotaDao

    companion object {
        @Volatile // todos los hilos ven siempre su valor actual
        private var Instance: AppDataBase? = null // donde se guarda la db: es null porque aún no existe

        fun getDataBase(context: Context): AppDataBase { // se necesita context para que Android sepa dónde guardar el archivo
            return Instance ?: synchronized(this) { // si ya existe la devuelve, si no solo deja entrar a un hilo
                Room.databaseBuilder<AppDataBase>(context.applicationContext, "diario_mascotas_db") // creación de la db
                    .setDriver(AndroidSQLiteDriver()) // indica qué SQLite usar
                    .build() // si no existe, crea la db
                    .also {Instance = it} // la guarda en Instance para que la próxima llamada la reutilice
            }
        }
    }
}
