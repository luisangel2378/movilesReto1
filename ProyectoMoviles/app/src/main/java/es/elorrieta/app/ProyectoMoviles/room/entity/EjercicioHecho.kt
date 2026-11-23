package es.elorrieta.app.ProyectoMoviles.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity (
    tableName = "EjercicioHecho",
    foreignKeys = [
        ForeignKey(entity = Client::class,
                   parentColumns = ["id"],
                   childColumns = ["clientID"],
                   onDelete = ForeignKey.CASCADE,
                   onUpdate = ForeignKey.CASCADE),
        ForeignKey(entity = Ejercicio::class,
                   parentColumns = ["id"],
                   childColumns = ["EjercicioID"],
                   onDelete = ForeignKey.CASCADE,
                   onUpdate = ForeignKey.CASCADE)
    ]
)
data class EjercicioHecho(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    @ColumnInfo(name = "clientID")
    var clientId: Int = 0,
    @ColumnInfo(name = "EjercicioID")
    var ejercicioID: Int = 0
)
