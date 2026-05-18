package com.medidores.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.medidores.app.data.local.MeterDatabase
import com.medidores.app.data.repository.MeterReadingRepository
import com.medidores.app.navigation.NavGraph
import com.medidores.app.ui.theme.MedidoresAppTheme
import com.medidores.app.viewmodel.MeterViewModel

/**
 * Actividad principal de la aplicación.
 * Inicializa la base de datos, el repositorio y el ViewModel,
 * luego configura la navegación y el tema de la UI.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa la base de datos y el repositorio
        val database = MeterDatabase.getDatabase(applicationContext)
        val repository = MeterReadingRepository(database.meterReadingDao())

        setContent {
            MedidoresAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Configura la navegación y el ViewModel
                    val navController = rememberNavController()
                    val viewModel: MeterViewModel = viewModel(
                        factory = MeterViewModel.Factory(repository)
                    )

                    NavGraph(
                        navController = navController,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}