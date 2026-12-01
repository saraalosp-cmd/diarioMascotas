package com.saraalos.diariomascotas.data

import android.provider.BaseColumns
import com.saraalos.diariomascotas.data.MascotaContract.MascotaEntry

object MascotaContract {
    object MascotaEntry: BaseColumns {
        const val TABLE_NAME = "mascota"
        const val COLUMN_NOMBRE = "nombre"
        const val COLUMN_ESPECIE = "especie"
        const val COLUMN_RAZA = "raza"
        const val COLUMN_SEXO = "sexo"
        const val COLUMN_NAC = "fecha_nacimiento"
        const val COLUMN_FOTO = "foto"
    }
}

const val SQL_CREATE_ENTRIES=
    "CREATE TABLE ${MascotaEntry.TABLE_NAME} (" +
            "${BaseColumns._ID} INTEGER PRIMARY KEY," +
            "${MascotaEntry.COLUMN_NOMBRE} TEXT NOT NULL," +
            "${MascotaEntry.COLUMN_ESPECIE} TEXT NOT NULL," +
            "${MascotaEntry.COLUMN_RAZA} TEXT NOT NULL DEFAULT 'Mestizo'," +
            "${MascotaEntry.COLUMN_SEXO} TEXT NOT NULL," +
            "${MascotaEntry.COLUMN_NAC} TEXT NOT NULL," +
            "${MascotaEntry.COLUMN_FOTO} TEXT)"

const val SQL_DELETE_ENTRIES = "DROP TABLE IF EXISTS ${MascotaEntry.TABLE_NAME}"