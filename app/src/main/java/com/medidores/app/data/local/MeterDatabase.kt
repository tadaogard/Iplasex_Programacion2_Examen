package com.medidores.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Base de datos SQLite de la aplicación usando Room.
 * Almacena las lecturas de medidores de servicios básicos.
 *
 * Implementa singleton para garantizar una única instancia de la BD.
 */
@Database(
    entities = [MeterReadingEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MeterDatabase : RoomDatabase() {

    abstract fun meterReadingDao(): MeterReadingDao

    companion object {
        @Volatile
        private var INSTANCE: MeterDatabase? = null

        /**
         * Obtiene la instancia única de la base de datos.
         * Usa synchronized para garantizar thread-safety.
         */
        fun getDatabase(context: Context): MeterDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MeterDatabase::class.java,
                    "meter_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}