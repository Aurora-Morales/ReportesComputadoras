package com.example.reportespc.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reportespc.R

@Composable
fun VistaLogin(navigateToHome: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Reportes de la sala de computo",
            fontSize = 36.sp
        )
        Spacer(modifier = Modifier.height(30.dp))
        Image(
            painter = painterResource(id = R.drawable.logoreporte),
            contentDescription = "Imagen de reporte",
            modifier = Modifier
                .size(250.dp)
                .clip(RoundedCornerShape(16.dp)) // esquinas redondeadas
                .border(2.dp, Color.Black, RoundedCornerShape(16.dp)), // borde con misma forma
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = { navigateToHome() }) {
            Text("Ingresar")
        }
    }
}