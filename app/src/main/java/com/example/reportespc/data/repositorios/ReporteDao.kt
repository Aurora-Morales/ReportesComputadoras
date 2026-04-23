package com.example.reportespc.data.repositorios

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.reportespc.data.entidades.Reporte
import kotlinx.coroutines.flow.Flow

@Dao
interface ReporteDao {
    //Inserta un nuevo reporte
    @Insert
    fun insertarReporte(reporte: Reporte)

    //Busca los reportes con la id
    @Query("SELECT * FROM reportes ORDER BY id DESC")
    fun obtenerTodosLosReportes(): Flow<List<Reporte>>
}