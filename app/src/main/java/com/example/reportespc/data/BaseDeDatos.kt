package com.example.reportespc.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.reportespc.data.entidades.Reporte
import com.example.reportespc.data.repositorios.ReporteDao

@Database(entities = [Reporte::class], version = 1, exportSchema = false)
abstract class ReporteDatabase : RoomDatabase() {
    abstract fun reporteDao(): ReporteDao

    companion object {
        @Volatile
        private var INSTANCE: ReporteDatabase? = null

        fun getDatabase(context: Context): ReporteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ReporteDatabase::class.java,
                    "reportes_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}