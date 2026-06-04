package ni.edu.uam.pruebaroom.repositorio

import androidx.room.Transaction
import ni.edu.uam.pruebaroom.DAO.EquipoDao
import ni.edu.uam.pruebaroom.DAO.PrestamoDao
import ni.edu.uam.pruebaroom.modelo.Prestamo


class PrestamoRepo(
    private val prestamoDao: PrestamoDao,
    private val equipoDao: EquipoDao
) {

    fun obtenerTodos() = prestamoDao.obtenerTodos()
    suspend fun insertar(prestamo: Prestamo) = prestamoDao.insertar(prestamo)
    suspend fun actualizar(prestamo: Prestamo) = prestamoDao.actualizar(prestamo)
    suspend fun eliminar(prestamo: Prestamo) = prestamoDao.eliminar(prestamo)
    fun buscar(texto: String) = prestamoDao.buscar(texto)
    fun obtenerPrestamosConEquipo() = prestamoDao.obtenerPrestamosConEquipo()
    fun buscarPrestamosConEquipo(texto: String) = prestamoDao.buscarPrestamosConEquipo(texto)

    @Transaction
    suspend fun registrarPrestamo(prestamo: Prestamo) {
        val disponible = equipoDao.estaDisponible(prestamo.equipoId)

        if (!disponible) {
            throw Exception("El equipo no está disponible")
        }

        prestamoDao.insertar(prestamo)
        equipoDao.marcarNoDisponible(prestamo.equipoId)
    }

    @Transaction
    suspend fun registrarDevolucion(prestamo: Prestamo, fechaDevolucion: String) {
        val prestamoFinalizado = Prestamo(
            id = prestamo.id,
            equipoId = prestamo.equipoId,
            solicitante = prestamo.solicitante,
            fechaPrestamo = prestamo.fechaPrestamo,
            fechaDevolucion = fechaDevolucion
        )
        prestamoDao.actualizar(prestamoFinalizado)
        equipoDao.marcarDisponible(prestamo.equipoId)
    }
}
