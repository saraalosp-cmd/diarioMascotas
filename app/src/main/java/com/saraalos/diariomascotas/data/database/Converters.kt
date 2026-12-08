package com.saraalos.diariomascotas.data.database

import androidx.room3.ColumnTypeConverter
import java.time.LocalDate

/**
 * Conversores de tipos para Room.
 * SQLite no tiene tipo fecha, así que LocalDate se guarda como texto "AAAA-MM-DD".
 * Están registrados en la AppDateBase con @ColumnTypeConverters.
 */
object Converters {

    /** Al guardar: convierte la fecha en texto. */
    @ColumnTypeConverter
    fun fromLocalDate(date: LocalDate?): String? {
        return date?.toString()
    }

    /** Al leer: convierte el texto guardado en fecha. */
    @ColumnTypeConverter
    fun toLocalDate(value: String?): LocalDate? {
        return value?.let {LocalDate.parse(it)}
    }
}