package ni.edu.uam.pruebaroom.database

import androidx.room.Database
import androidx.room.RoomDatabase
import ni.edu.uam.pruebaroom.DAO.EquipoDao
import ni.edu.uam.pruebaroom.DAO.PrestamoDao
import ni.edu.uam.pruebaroom.modelo.Equipo
import ni.edu.uam.pruebaroom.modelo.Prestamo


@Database(
    entities = [
        Equipo::class,
        Prestamo::class
    ],
    version = 1
)
abstract class AppDataBase : RoomDatabase() {
    abstract fun equipoDao(): EquipoDao
    abstract fun prestamoDao(): PrestamoDao
}