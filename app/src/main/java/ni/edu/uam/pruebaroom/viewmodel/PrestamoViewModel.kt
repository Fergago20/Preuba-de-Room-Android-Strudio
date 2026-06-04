package ni.edu.uam.pruebaroom.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ni.edu.uam.pruebaroom.modelo.Prestamo
import ni.edu.uam.pruebaroom.modelo.PrestamoConEquipo
import ni.edu.uam.pruebaroom.repositorio.PrestamoRepo

class PrestamoViewModel(private val prestamoRepo: PrestamoRepo) : ViewModel() {
    private val _prestamos = MutableStateFlow<List<Prestamo>>(emptyList())
    private val _prestamosConEquipo = MutableStateFlow<List<PrestamoConEquipo>>(emptyList())

    val prestamos = _prestamos.asStateFlow()
    val prestamosConEquipo = _prestamosConEquipo.asStateFlow()

    init {
        viewModelScope.launch {
            prestamoRepo.obtenerTodos().collect {
                _prestamos.value = it
            }
        }
        viewModelScope.launch {
            prestamoRepo.obtenerPrestamosConEquipo().collect {
                _prestamosConEquipo.value = it
            }
        }
    }

    fun insertar(prestamo: Prestamo) {
        viewModelScope.launch {
            prestamoRepo.insertar(prestamo)
        }
    }

    suspend fun registrarPrestamo(prestamo: Prestamo) {
        prestamoRepo.registrarPrestamo(prestamo)
    }

    suspend fun registrarDevolucion(prestamo: Prestamo, fechaDevolucion: String) {
        prestamoRepo.registrarDevolucion(prestamo, fechaDevolucion)
    }

    fun actualizar(prestamo: Prestamo) {
        viewModelScope.launch {
            prestamoRepo.actualizar(prestamo)
        }
    }

    fun eliminar(prestamo: Prestamo) {
        viewModelScope.launch {
            prestamoRepo.eliminar(prestamo)
        }
    }

    fun buscar(texto: String) {
        viewModelScope.launch {
            prestamoRepo.buscar(texto).collect {
                _prestamos.value = it
            }
        }
    }

    fun obtenerPrestamosConEquipo() {
        viewModelScope.launch {
            prestamoRepo.obtenerPrestamosConEquipo().collect {
                _prestamosConEquipo.value = it
            }
        }
    }

    fun buscarPrestamosConEquipo(texto: String) {
        viewModelScope.launch {
            prestamoRepo.buscarPrestamosConEquipo(texto).collect {
                _prestamosConEquipo.value = it
            }
        }
    }
}
