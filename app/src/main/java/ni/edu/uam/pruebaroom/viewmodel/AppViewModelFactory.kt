package ni.edu.uam.pruebaroom.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import ni.edu.uam.pruebaroom.repositorio.EquipoRepo
import ni.edu.uam.pruebaroom.repositorio.PrestamoRepo

class AppViewModelFactory(
    private val equipoRepo: EquipoRepo,
    private val prestamoRepo: PrestamoRepo
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(EquipoViewModel::class.java) -> {
                EquipoViewModel(equipoRepo) as T
            }

            modelClass.isAssignableFrom(PrestamoViewModel::class.java) -> {
                PrestamoViewModel(prestamoRepo) as T
            }

            else -> throw IllegalArgumentException("ViewModel no soportado: ${modelClass.name}")
        }
    }
}

