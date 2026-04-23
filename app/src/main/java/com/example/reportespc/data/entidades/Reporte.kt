package com.example.reportespc.data.entidades

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reportes")
data class Reporte(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val idEquipo: String,
    val descripcion: String,
    val imageUri: String
)