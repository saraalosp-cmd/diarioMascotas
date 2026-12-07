package com.saraalos.diariomascotas.data.database

import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.dao.MascotaDao

@Database(entities = [Mascota::class], version = 1)
@ColumnTypeConverters(Converters::class)
abstract class AppDataBase: RoomDatabase() {
    abstract fun mascotaDao(): MascotaDao
}
