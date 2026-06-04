package ni.edu.uam.pruebaroom.modelo

import androidx.room.*

@Entity(tableName = "prestamos")
class Prestamo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val equipoId: Int,

    val solicitante: String,

    val fechaPrestamo: String,

    val fechaDevolucion: String?) {

}