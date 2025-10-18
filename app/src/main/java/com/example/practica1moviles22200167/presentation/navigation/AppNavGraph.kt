package com.example.practica1moviles22200167.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.practica1moviles22200167.presentation.components.ActividadFisicaScreen
import com.example.practica1moviles22200167.presentation.components.CatalogoAutoScreen
import com.example.practica1moviles22200167.presentation.components.ConsumoAguaScreen
import com.example.practica1moviles22200167.presentation.home.HomeScreen

@Composable
fun AppNavGraph(modifier: Modifier = Modifier, navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.HomeScreen.route,
        modifier = modifier
    ) {
        composable(Routes.HomeScreen.route) {
            HomeScreen(navController = navController)
        }
        composable(Routes.ConsumoAguaScreen.route) {
            ConsumoAguaScreen(navController = navController)
        }
        composable(Routes.ActividadFisicaScreen.route) {
            ActividadFisicaScreen(navController = navController)
        }
        composable(Routes.CatalogoAutoScreen.route) {
            CatalogoAutoScreen(navController = navController)
        }
    }
}