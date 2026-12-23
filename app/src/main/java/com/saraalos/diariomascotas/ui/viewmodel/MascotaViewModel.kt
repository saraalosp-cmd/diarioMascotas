package com.saraalos.diariomascotas.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.dao.MascotaDao
import com.saraalos.diariomascotas.data.database.AppDataBase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel de las mascotas, compartido por Inicio y el formulario.
 * Hace de intermediario entre las pantallas y la base de datos (las pantallas no usan el DAO directamente).
 */

class MascotaViewModel(private val dao: MascotaDao): ViewModel() {

    // Lista de mascotas. La privada solo cambia el ViewModel: la pública es de solo lectura para las pantallas.
    private val _mascotas = MutableStateFlow<List<Mascota>>(emptyList())
    val mascotas: StateFlow<List<Mascota>> = _mascotas.asStateFlow()

    init {
        loadMascotas()
    }

    /** Escucha la tabla: cada vez que cambia, Room envía la lista nueva y se actualiza [mascotas]. */
    private fun loadMascotas() {
        viewModelScope.launch {
            dao.getAll().collect { lista ->
                _mascotas.value = lista
            }
        }
    }

    /** Inserta una mascota nueva. */
    fun guardarMascota(mascota: Mascota) {
        viewModelScope.launch {
            dao.insertAll(mascota)
        }
    }

    /** Devuelve la mascota con ese id (para rellenar el formulario al editar). Suspend porque hay que esperar el resultado. */
    suspend fun obtenerMascota (id: Long): Mascota? {
        return dao.getById(id)
    }

    /** Guarda los cambios de una mascota existente. */
    fun actualizarMascota(mascota: Mascota) {
        viewModelScope.launch {
            dao.update(mascota)
        }
    }

    /** Elimina la mascota con ese id. */
    fun eliminarMascota(id: Long) {
        viewModelScope.launch{
            dao.deleteById(id)
        }
    }

    fun observarMascota(id: Long): Flow<Mascota?> = dao.getByIdFlow(id)

    /** Indica cómo crear el viewModel: necesita el DAO, que se obtiene de la base de datos. */
    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]!!
                MascotaViewModel(AppDataBase.getDataBase(app).mascotaDao())
            }
        }
    }
}