package ni.edu.uam.pruebaroom.modelo

import androidx.room.*

@Entity(
    tableName = "prestamos",
    foreignKeys = [
        ForeignKey(
            entity = Equipo::class,
            parentColumns = ["id"],
            childColumns = ["equipoId"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ],
    indices = [Index("equipoId")]
)
class Prestamo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val equipoId: Int,

    val solicitante: String,

    val fechaPrestamo: String,

    val fechaDevolucion: String?) {

}