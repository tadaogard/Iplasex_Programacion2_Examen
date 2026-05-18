package com.medidores.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object para las operaciones CRUD de lecturas de medidores.
 * Proporciona métodos para consultar, insertar y eliminar registros de la BD.
 */
@Dao
interface MeterReadingDao {

    /** Obtiene todas las lecturas ordenadas por fecha de creación descendente */
    @Query("SELECT * FROM meter_readings ORDER BY timestamp DESC")
    fun getAllReadings(): Flow<List<MeterReadingEntity>>

    /** Obtiene lecturas filtradas por tipo de servicio */
    @Query("SELECT * FROM meter_readings WHERE type = :type ORDER BY timestamp DESC")
    fun getReadingsByType(type: String): Flow<List<MeterReadingEntity>>

    /** Inserta una nueva lectura, reemplaza si existe conflicto */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReading(reading: MeterReadingEntity): Long

    /** Elimina una lectura por su identificador */
    @Query("DELETE FROM meter_readings WHERE id = :id")
    suspend fun deleteReading(id: Long)

    /** Obtiene una lectura específica por su identificador */
    @Query("SELECT * FROM meter_readings WHERE id = :id")
    suspend fun getReadingById(id: Long): MeterReadingEntity?
}