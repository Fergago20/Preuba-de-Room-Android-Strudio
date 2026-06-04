package ni.edu.uam.pruebaroom.modelo

import androidx.room.*

data class PrestamoConEquipo(
    @Embedded val prestamo: Prestamo,
    @Relation(
        parentColumn = "equipoId",
        entityColumn = "id"
    )
    val equipo: Equipo
)
