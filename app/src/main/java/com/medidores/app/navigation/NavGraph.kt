package com.medidores.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.medidores.app.ui.screens.FormScreen
import com.medidores.app.ui.screens.ListScreen
import com.medidores.app.viewmodel.MeterViewModel

/**
 * Configura la navegación entre pantallas de la aplicación.
 * Utiliza el Navigation Component de Jetpack Compose.
 *
 * @param navController Controlador de navegación
 * @param viewModel ViewModel compartido entre pantallas
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: MeterViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.List.route
    ) {
        composable(Screen.List.route) {
            ListScreen(
                viewModel = viewModel,
                onNavigateToForm = {
                    navController.navigate(Screen.Form.route)
                }
            )
        }
        composable(Screen.Form.route) {
            FormScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}