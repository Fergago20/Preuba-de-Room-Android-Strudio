package ni.edu.uam.pruebaroom.DAO

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import ni.edu.uam.pruebaroom.modelo.Prestamo
import ni.edu.uam.pruebaroom.modelo.PrestamoConEquipo

@Dao
interface PrestamoDao {
    @Query("SELECT * FROM prestamos")
    fun obtenerTodos(): Flow<List<Prestamo>>

    @Insert
    suspend fun insertar(prestamo: Prestamo): Long

    @Update
    suspend fun actualizar(prestamo: Prestamo)

    @Delete
    suspend fun eliminar(prestamo: Prestamo)

    @Query("""
        SELECT * FROM prestamos
        WHERE solicitante LIKE '%' || :texto || '%'
        OR CAST(equipoId AS TEXT) LIKE '%' || :texto || '%'
    """)
    fun buscar(texto: String): Flow<List<Prestamo>>

    @Transaction
    @Query("SELECT * FROM prestamos")
    fun obtenerPrestamosConEquipo(): Flow<List<PrestamoConEquipo>>

    @Transaction
    @Query("""
        SELECT * FROM prestamos
        WHERE solicitante LIKE '%' || :texto || '%'
        OR CAST(equipoId AS TEXT) LIKE '%' || :texto || '%'
    """)
    fun buscarPrestamosConEquipo(texto: String): Flow<List<PrestamoConEquipo>>
}
