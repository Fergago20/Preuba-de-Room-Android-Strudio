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

}