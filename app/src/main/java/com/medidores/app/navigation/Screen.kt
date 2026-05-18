package com.medidores.app.navigation

/**
 * Define las rutas de navegación de la aplicación.
 * Cada pantalla tiene una ruta única para el Navigation Component.
 */
sealed class Screen(val route: String) {
    data object List : Screen("list")
    data object Form : Screen("form")
}