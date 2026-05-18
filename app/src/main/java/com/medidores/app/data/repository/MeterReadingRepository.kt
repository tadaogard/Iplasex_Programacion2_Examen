package com.medidores.app.data.repository

import com.medidores.app.data.local.MeterReadingEntity
import com.medidores.app.data.local.MeterReadingDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Modelo de dominio que representa una lectura de medidor.
 * Se utiliza en la capa de presentación.
 */
data class MeterReading(
    val id: Long = 0,
    val type: MeterType,
    val value: Double,
    val date: Long,
    val timestamp: Long = System.currentTimeMillis()
)

/**
 * Enum que define los tipos de servicios básicos soportados.
 * @property value Valor usado para persistencia en BD
 */
enum class MeterType(val value: String) {
    WATER("water"),
    ELECTRICITY("electricity"),
    GAS("gas");

    companion object {
        /** Convierte string a MeterType, devuelve WATER por defecto */
        fun fromString(value: String): MeterType {
            return entries.find { it.value == value } ?: WATER
        }
    }
}

/**
 * Repositorio que abstrae el acceso a datos de lecturas de medidores.
 * Implementa el patrón Repository para separar la lógica de acceso a datos.
 */
class MeterReadingRepository(private val dao: MeterReadingDao) {

    /**
     * Obtiene todas las lecturas convertidas a modelo de dominio.
     * Mapea las entidades de Room al modelo de la app.
     */
    fun getAllReadings(): Flow<List<MeterReading>> {
        return dao.getAllReadings().map { entities ->
            entities.map { entity ->
                MeterReading(
                    id = entity.id,
                    type = MeterType.fromString(entity.type),
                    value = entity.value,
                    date = entity.date,
                    timestamp = entity.timestamp
                )
            }
        }
    }

    /** Inserta una nueva lectura convirtiendo el modelo a entidad */
    suspend fun insertReading(reading: MeterReading): Long {
        val entity = MeterReadingEntity(
            id = reading.id,
            type = reading.type.value,
            value = reading.value,
            date = reading.date,
            timestamp = reading.timestamp
        )
        return dao.insertReading(entity)
    }

    /** Elimina una lectura por su identificador */
    suspend fun deleteReading(id: Long) {
        dao.deleteReading(id)
    }
}