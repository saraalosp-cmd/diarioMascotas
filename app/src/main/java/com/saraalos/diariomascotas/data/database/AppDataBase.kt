package com.saraalos.diariomascotas.data.database

import android.content.Context
import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.dao.MascotaDao

/** Base de datos de la app. Room genera la implementación al compilar.
 *
 * - entities: tablas que contiene (de momento solo mascota).
 * - version: versión del esquema, sube cuando cambia alguna tabla.
 * - ColumnTypeConverters: registra los conversores para guardar tipos como LocalDate.
 */
@Database(entities = [Mascota::class], version = 1, exportSchema = false)
@ColumnTypeConverters(Converters::class)

abstract class AppDataBase: RoomDatabase() {

    /** Da acceso a las consultas de la tabla masccota. */
    abstract fun mascotaDao(): MascotaDao

    /** Equivalente a static en Java: permite llamar a AppDataBase.getDataBase() sin crear un objeto. */
    companion object {

        /** Única instancia de la base de datos (null hasta que se crea).
         * @Volatile hace que todos los hilos vean siempre su valor actual. */
        @Volatile
        private var Instance: AppDataBase? = null

        /** Devuelve la base de datos, creándola por primera vez.
         * Así toda la app comparte una sola conexión.
         */
        fun getDataBase(context: Context): AppDataBase {
            return Instance ?: synchronized(this) {    // si ya existe la devuelve; si no, solo deja entrar a un hilo
                Room.databaseBuilder<AppDataBase>(context.applicationContext, "diario_mascotas_db")
                    .setDriver(AndroidSQLiteDriver())        // SQLite de Android (obligatorio en Room 3)
                    .build()                                 // crea el archivo y las tablas si no existen
                    .also {Instance = it}                    // la guarda para reutilizarla
            }
        }
    }
}
