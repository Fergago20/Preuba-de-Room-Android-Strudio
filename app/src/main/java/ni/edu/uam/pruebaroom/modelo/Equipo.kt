package ni.edu.uam.pruebaroom.modelo

import androidx.room.*

@Entity(tableName = "equipos")
class Equipo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,

    val categoria: String,

    val marca: String,

    val numeroSerie: String,

    val disponible: Boolean = true
) {

}