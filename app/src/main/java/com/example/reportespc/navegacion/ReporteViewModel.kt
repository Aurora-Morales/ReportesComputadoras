package com.example.reportespc.navegacion

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.reportespc.data.ReporteDatabase
import com.example.reportespc.data.entidades.Reporte
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ReporteViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = ReporteDatabase.getDatabase(application).reporteDao()

    // Lista reactiva de reportes
    val reportes = dao.obtenerTodosLosReportes()

    //Errores de validacion
    var idEquipo = mutableStateOf("")
    var descripcion = mutableStateOf("")
    var imageUriTemp = mutableStateOf<String?>(null)

    fun guardarReporte() {
        viewModelScope.launch {
            val uri = imageUriTemp.value
            if (idEquipo.value.isNotBlank() && descripcion.value.isNotBlank() && uri != null) {
                val nuevoReporte = Reporte(
                    idEquipo = idEquipo.value,
                    descripcion = descripcion.value,
                    imageUri = uri
                )
                withContext(Dispatchers.IO) {
                    dao.insertarReporte(nuevoReporte)
                }
                limpiarFormulario()
            }
        }
    }

    fun limpiarFormulario() {
        idEquipo.value = ""
        descripcion.value = ""
        imageUriTemp.value = null
    }
}