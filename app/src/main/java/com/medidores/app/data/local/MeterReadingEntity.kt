package com.medidores.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad que representa una lectura de medidor en la base de datos.
 * Se mapea a la tabla "meter_readings" en SQLite mediante Room.
 *
 * @property id Identificador único auto-generado
 * @property type Tipo de servicio: "water", "electricity" o "gas"
 * @property value Valor numérico leído del medidor
 * @property date Fecha de la lectura en milisegundos
 * @property timestamp Fecha de creación del registro
 */
@Entity(tableName = "meter_readings")
data class MeterReadingEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: String,
    val value: Double,
    val date: Long,
    val timestamp: Long = System.currentTimeMillis()
)