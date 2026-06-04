package ni.edu.uam.pruebaroom.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ni.edu.uam.pruebaroom.modelo.Equipo
import ni.edu.uam.pruebaroom.repositorio.EquipoRepo

class EquipoViewModel(private val equipoRepo: EquipoRepo) : ViewModel() {
    private val _equipos = MutableStateFlow<List<Equipo>>(emptyList())

    val equipos = _equipos.asStateFlow()

    init {
        viewModelScope.launch {
            equipoRepo.obtenerTodos().collect {
                _equipos.value = it
            }
        }
    }

    fun insertar(equipo: Equipo) {
        viewModelScope.launch {
            equipoRepo.insertar(equipo)
        }
    }

    fun actualizar(equipo: Equipo) {
        viewModelScope.launch {
            equipoRepo.actualizar(equipo)
        }
    }

    fun eliminar(equipo: Equipo) {
        viewModelScope.launch {
            equipoRepo.eliminar(equipo)
        }
    }

    fun buscar(texto: String) {
        viewModelScope.launch {
            equipoRepo.buscar(texto).collect {
                _equipos.value = it
            }
        }
    }
}