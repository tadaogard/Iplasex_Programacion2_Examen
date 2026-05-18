package com.medidores.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.medidores.app.R
import com.medidores.app.data.repository.MeterReading
import com.medidores.app.data.repository.MeterType
import com.medidores.app.viewmodel.MeterViewModel
import java.text.SimpleDateFormat
import java.util.*

/**
 * Pantalla principal que muestra la lista de lecturas de medidores.
 * Utiliza LazyColumn para mostrar los registros de manera eficiente.
 *
 * @param viewModel ViewModel que provee el estado de las lecturas
 * @param onNavigateToForm Callback para navegar al formulario de registro
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    viewModel: MeterViewModel,
    onNavigateToForm: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.title_list)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToForm,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.btn_add)
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            } else if (uiState.readings.isEmpty()) {
                Text(
                    text = stringResource(R.string.no_readings),
                    modifier = Modifier.align(Alignment.Center),
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                // Lista dinámica con LazyColumn
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.readings) { reading ->
                        ReadingCard(reading = reading)
                    }
                }
            }
        }
    }
}

/**
 * Componente visual que representa una lectura de medidor en la lista.
 * Muestra el icono, tipo, valor y fecha de la lectura.
 */
@Composable
fun ReadingCard(reading: MeterReading) {
    val (iconRes, color, typeName) = when (reading.type) {
        MeterType.WATER -> Triple(R.drawable.ic_water_drop, Color(0xFF2196F3), stringResource(R.string.type_water))
        MeterType.ELECTRICITY -> Triple(R.drawable.ic_electricity, Color(0xFFFFC107), stringResource(R.string.type_electricity))
        MeterType.GAS -> Triple(R.drawable.ic_gas, Color(0xFF4CAF50), stringResource(R.string.type_gas))
    }

    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val formattedDate = dateFormat.format(Date(reading.date))

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = typeName,
                    tint = color,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = typeName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${stringResource(R.string.hint_value)}: ${reading.value}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "${stringResource(R.string.hint_date)}: $formattedDate",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }
    }
}