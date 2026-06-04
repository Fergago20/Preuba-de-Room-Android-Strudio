package ni.edu.uam.pruebaroom.repositorio

import ni.edu.uam.pruebaroom.DAO.PrestamoDao
import ni.edu.uam.pruebaroom.modelo.Prestamo


class PrestamoRepo(
    private val prestamoDao: PrestamoDao
) {

    fun obtenerTodos() = prestamoDao.obtenerTodos()
    suspend fun insertar(prestamo: Prestamo) = prestamoDao.insertar(prestamo)
    suspend fun actualizar(prestamo: Prestamo) = prestamoDao.actualizar(prestamo)
    suspend fun eliminar(prestamo: Prestamo) = prestamoDao.eliminar(prestamo)
    fun buscar(texto: String) = prestamoDao.buscar(texto)
    fun obtenerPrestamosConEquipo() = prestamoDao.obtenerPrestamosConEquipo()

}