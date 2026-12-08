package com.saraalos.diariomascotas.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.saraalos.diariomascotas.data.dao.MascotaDao
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import com.saraalos.diariomascotas.data.Mascota
import com.saraalos.diariomascotas.data.database.AppDataBase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class InicioViewModel(private val dao: MascotaDao): ViewModel() {

    private val _mascotas = MutableStateFlow<List<Mascota>>(emptyList())
    val mascotas: StateFlow<List<Mascota>> = _mascotas.asStateFlow()

    init {
        loadMascotas()
    }

    private fun loadMascotas() {
        viewModelScope.launch{
            dao.getAll().collect { lista ->
                _mascotas.value = lista
            }
        }
    }
    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY]!!
                InicioViewModel(AppDataBase.getDataBase(app).mascotaDao())
            }
        }
    }
}