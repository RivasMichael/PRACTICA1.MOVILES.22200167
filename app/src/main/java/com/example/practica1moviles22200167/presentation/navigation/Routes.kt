package com.example.practica1moviles22200167.presentation.navigation

sealed class Routes(val route: String) {
    object HomeScreen : Routes("home")
    object ConsumoAguaScreen : Routes("consumo_agua")
    object ActividadFisicaScreen : Routes("actividad_fisica")
    object CatalogoAutoScreen : Routes("catalogo_auto")
}