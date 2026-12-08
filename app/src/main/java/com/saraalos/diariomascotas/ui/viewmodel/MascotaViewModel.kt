package com.saraalos.diariomascotas.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.dao.MascotaDao
import com.saraalos.diariomascotas.data.database.AppDataBase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MascotaViewModel(private val dao: MascotaDao): ViewModel() {

    private val _mascotas = MutableStateFlow<List<Mascota>>(emptyList())
    val mascotas: StateFlow<List<Mascota>> = _mascotas.asStateFlow()

    init {
        loadMascotas()
    }

    private fun loadMascotas() {
        viewModelScope.launch {
            dao.getAll().collect { lista ->
                _mascotas.value = lista
            }
        }
    }

    fun guardarMascota(mascota: Mascota) {
        viewModelScope.launch {
            dao.insertAll(mascota)
        }
    }

    suspend fun obtenerMascota (id: Long): Mascota? {
        return dao.getById(id)
    }

    fun actualizarMascota(mascota: Mascota) {
        viewModelScope.launch {
            dao.update(mascota)
        }
    }

    fun eliminarMascota(id: Long) {
        viewModelScope.launch{
            dao.deleteById(id)
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]!!
                MascotaViewModel(AppDataBase.getDataBase(app).mascotaDao())
            }
        }
    }
}