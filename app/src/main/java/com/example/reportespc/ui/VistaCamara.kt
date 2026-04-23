package com.example.reportespc.ui

import android.Manifest
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import com.example.reportespc.navegacion.ReporteViewModel
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.toString

@Composable
fun VistaCamara(
    viewModel: ReporteViewModel,
    navigateBack: () -> Unit
) {
    val context = LocalContext.current
    var tempUri by remember { mutableStateOf<Uri?>(null) }

    //Launcher de cámara
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && tempUri != null) {
            viewModel.imageUriTemp.value = tempUri.toString()
        }
    }

    // Launcher de galería
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            try {
                // Persistir permiso de lectura
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (e: Exception) {
                // Algunos dispositivos no lo permiten, no es crítico
            }
            viewModel.imageUriTemp.value = it.toString()
        }
    }

    //Permiso de cámara
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val file = crearArchivo(context)
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.provider",
                file
            )
            tempUri = uri
            cameraLauncher.launch(uri)
        } else {
            println("Permiso de cámara denegado")
        }
    }

    // UI
    Column(
        modifier = Modifier.Companion
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.Companion.CenterHorizontally
    ) {

        //Vista previa
        if (viewModel.imageUriTemp.value != null) {
            AsyncImage(
                model = Uri.parse(viewModel.imageUriTemp.value),
                contentDescription = "Foto del reporte",
                modifier = Modifier.Companion
                    .size(300.dp)
                    .padding(bottom = 20.dp)
            )
            Text("Imagen lista para guardarse")
        } else {
            Text("Aún no hay imagen", modifier = Modifier.Companion.padding(bottom = 20.dp))
        }

        Spacer(modifier = Modifier.Companion.height(20.dp))

        //Botón cámara
        Button(
            onClick = {
                permissionLauncher.launch(Manifest.permission.CAMERA)
            },
            modifier = Modifier.Companion.fillMaxWidth()
        ) {
            Text(
                if (viewModel.imageUriTemp.value == null)
                    "Tomar Foto"
                else
                    "Tomar Otra Foto"
            )
        }

        Spacer(modifier = Modifier.Companion.height(10.dp))

        //Botón galería
        Button(
            onClick = {
                galleryLauncher.launch("image/*")
            },
            modifier = Modifier.Companion.fillMaxWidth()
        ) {
            Text("Seleccionar de Galería")
        }

        Spacer(modifier = Modifier.Companion.height(10.dp))

        //Guardar
        Button(
            onClick = {
                viewModel.guardarReporte()
                navigateBack()
            },
            modifier = Modifier.Companion.fillMaxWidth(),
            enabled = viewModel.imageUriTemp.value != null
        ) {
            Text("Guardar Reporte y Regresar")
        }
    }
}

// Crear archivo temporal para la cámara
fun crearArchivo(context: Context): File {
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
    val fileName = "REPORTE_${timeStamp}_"
    val directory = context.filesDir
    return File.createTempFile(fileName, ".jpg", directory)
}