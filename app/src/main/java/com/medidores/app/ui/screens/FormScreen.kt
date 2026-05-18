package com.medidores.app.ui.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.medidores.app.R
import com.medidores.app.data.repository.MeterType
import com.medidores.app.viewmodel.MeterViewModel
import java.text.SimpleDateFormat
import java.util.*

/**
 * Pantalla de formulario para registrar una nueva lectura de medidor.
 * Permite seleccionar el tipo de servicio, ingresar el valor y seleccionar la fecha.
 *
 * @param viewModel ViewModel que gestiona el estado del formulario
 * @param onNavigateBack Callback para volver a la pantalla anterior
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    viewModel: MeterViewModel,
    onNavigateBack: () -> Unit
) {
    val formState by viewModel.formState.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val toastMessage = stringResource(R.string.reading_saved)
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    LaunchedEffect(uiState.saveSuccess) {
        if (uiState.saveSuccess) {
            snackbarHostState.showSnackbar(toastMessage)
            viewModel.clearSaveSuccess()
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.title_form)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.label_type),
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                MeterType.entries.forEach { type ->
                    TypeSelector(
                        type = type,
                        isSelected = formState.selectedType == type,
                        onClick = { viewModel.updateSelectedType(type) }
                    )
                }
            }

            if (formState.typeError != null) {
                Text(
                    text = stringResource(R.string.error_type_required),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            OutlinedTextField(
                value = formState.value,
                onValueChange = { viewModel.updateValue(it) },
                label = { Text(stringResource(R.string.hint_value)) },
                modifier = Modifier.fillMaxWidth(),
                isError = formState.valueError != null,
                singleLine = true
            )

            if (formState.valueError != null) {
                Text(
                    text = stringResource(R.string.error_value_required),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            OutlinedTextField(
                value = dateFormat.format(Date(formState.date)),
                onValueChange = {},
                label = { Text(stringResource(R.string.hint_date)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val calendar = Calendar.getInstance()
                        DatePickerDialog(
                            context,
                            { _, year, month, day ->
                                calendar.set(year, month, day)
                                viewModel.updateDate(calendar.timeInMillis)
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    },
                enabled = false,
                readOnly = true
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { viewModel.saveReading() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.btn_save))
            }

            OutlinedButton(
                onClick = onNavigateBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.btn_cancel))
            }
        }
    }
}

/**
 * Componente selector de tipo de medidor.
 * Muestra iconos representativos para agua, luz y gas con selección visual.
 */
@Composable
fun TypeSelector(
    type: MeterType,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val (iconRes, color, labelRes) = when (type) {
        MeterType.WATER -> Triple(R.drawable.ic_water_drop, Color(0xFF2196F3), R.string.type_water)
        MeterType.ELECTRICITY -> Triple(R.drawable.ic_electricity, Color(0xFFFFC107), R.string.type_electricity)
        MeterType.GAS -> Triple(R.drawable.ic_gas, Color(0xFF4CAF50), R.string.type_gas)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .background(
                if (isSelected) color.copy(alpha = 0.2f) else Color.Transparent
            )
            .padding(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(if (isSelected) color else color.copy(alpha = 0.5f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = stringResource(labelRes),
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(labelRes),
            style = MaterialTheme.typography.bodySmall,
            color = if (isSelected) color else Color.Gray
        )
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}