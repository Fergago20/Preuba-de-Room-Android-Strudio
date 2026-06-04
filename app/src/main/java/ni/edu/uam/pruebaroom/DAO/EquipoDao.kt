package ni.edu.uam.pruebaroom.DAO

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import ni.edu.uam.pruebaroom.modelo.Equipo

@Dao
interface EquipoDao {
    @Query("SELECT * FROM equipos")
    fun obtenerTodos(): Flow<List<Equipo>>

    @Insert
    suspend fun insertar(equipo: Equipo): Long

    @Update
    suspend fun actualizar(equipo: Equipo)

    @Delete
    suspend fun eliminar(equipo: Equipo)

    @Query("""
        SELECT * FROM equipos
        WHERE nombre LIKE '%' || :texto || '%'
        OR numeroSerie LIKE '%' || :texto || '%'
    """)
    fun buscar(texto: String): Flow<List<Equipo>>

    @Query("""
        UPDATE equipos
        SET disponible = 0
        WHERE id = :equipoId
    """)
    suspend fun marcarNoDisponible(equipoId: Int)

    @Query("""
        UPDATE equipos
        SET disponible = 1
        WHERE id = :equipoId
    """)
    suspend fun marcarDisponible(equipoId: Int)

    @Query("""
        SELECT disponible
        FROM equipos
        WHERE id = :equipoId
    """)
    suspend fun estaDisponible(equipoId: Int): Boolean

}