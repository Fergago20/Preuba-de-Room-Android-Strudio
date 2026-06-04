package ni.edu.uam.pruebaroom.repositorio

import ni.edu.uam.pruebaroom.DAO.EquipoDao
import ni.edu.uam.pruebaroom.modelo.Equipo

class EquipoRepo(
    private val equipoDao: EquipoDao
) {
    fun obtenerTodos() = equipoDao.obtenerTodos()
    suspend fun insertar(equipo: Equipo) = equipoDao.insertar(equipo)
    suspend fun actualizar(equipo: Equipo) = equipoDao.actualizar(equipo)
    suspend fun eliminar(equipo: Equipo) = equipoDao.eliminar(equipo)
}