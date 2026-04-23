package com.example.reportespc.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.reportespc.ui.VistaCamara
import com.example.reportespc.ui.VistaHome
import com.example.reportespc.ui.VistaLogin


import android.app.Application

import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.reportespc.ui.VistaListaReportes

@Composable
fun NavigationWrapper() {
    //Crea un control de navegación (Cambio de pantallas)
    val navController = rememberNavController()
    //Da el contexto de Android actual (Accede a recursos, crea objetos, Accede a Application, SharedPreferences, etc.)
    val context = LocalContext.current
    //Realiz al MVVM
    val viewModel: ReporteViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory.getInstance(context.applicationContext as Application)
    )

    //Contenedor del sistema de navegacion y las rutas posibles
    NavHost(navController = navController, startDestination = Login) {
        //Defina la pantalla navegable y se renderiza
        //Si la ruta actual es Login ejecutar VistaLogin
        composable<Login> {
            VistaLogin(
                navigateToHome = {
                    navController.navigate(Home) {
                        popUpTo(Login) { inclusive = true }
                    }
                }
            )
        }

        //Si la ruta actual es Home ejecutar VistaHome
        composable<Home> {
            VistaHome(
                viewModel = viewModel,
                navigateToCamara = { navController.navigate(Camara) },
                navigateToLista = { navController.navigate(ListaReportes) }
            )
        }

        //Si la ruta actual es Camara ejecutar VistaCamara
        composable<Camara> {
            VistaCamara(
                viewModel = viewModel,
                navigateBack = { navController.popBackStack() }
            )
        }

        //Si la ruta actual es ListaReportes ejecutar VistaListaReportes
        composable<ListaReportes> {
            VistaListaReportes(
                viewModel = viewModel,
                navigateBack = { navController.popBackStack() }
            )
        }
    }
}