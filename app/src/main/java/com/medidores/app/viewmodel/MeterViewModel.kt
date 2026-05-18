package com.medidores.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.medidores.app.data.repository.MeterReading
import com.medidores.app.data.repository.MeterReadingRepository
import com.medidores.app.data.repository.MeterType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Estado de la UI para la pantalla de listado de lecturas.
 */
data class MeterUiState(
    val readings: List<MeterReading> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val saveSuccess: Boolean = false
)

/**
 * Estado del formulario de registro de lecturas.
 */
data class FormState(
    val selectedType: MeterType? = null,
    val value: String = "",
    val date: Long = System.currentTimeMillis(),
    val valueError: String? = null,
    val typeError: String? = null,
    val dateError: String? = null
)

/**
 * ViewModel que gestiona el estado de las pantallas de la aplicación.
 * Maneja la carga de lecturas desde la base de datos y el guardado de nuevas lecturas.
 * Usa corrutinas para operaciones asincrónicas y StateFlow para el estado reactivo.
 */
class MeterViewModel(private val repository: MeterReadingRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(MeterUiState(isLoading = true))
    val uiState: StateFlow<MeterUiState> = _uiState.asStateFlow()

    private val _formState = MutableStateFlow(FormState())
    val formState: StateFlow<FormState> = _formState.asStateFlow()

    init {
        // Carga las lecturas al inicializar el ViewModel
        loadReadings()
    }

    // Carga las lecturas desde Room usando corrutinas
    private fun loadReadings() {
        viewModelScope.launch {
            repository.getAllReadings().collect { readings ->
                _uiState.value = _uiState.value.copy(
                    readings = readings,
                    isLoading = false
                )
            }
        }
    }

    /** Actualiza el tipo de medidor seleccionado en el formulario */
    fun updateSelectedType(type: MeterType) {
        _formState.value = _formState.value.copy(
            selectedType = type,
            typeError = null
        )
    }

    /** Actualiza el valor del medidor en el formulario */
    fun updateValue(value: String) {
        _formState.value = _formState.value.copy(
            value = value,
            valueError = null
        )
    }

    /** Actualiza la fecha seleccionada en el formulario */
    fun updateDate(date: Long) {
        _formState.value = _formState.value.copy(
            date = date,
            dateError = null
        )
    }

    /**
     * Valida los campos del formulario y guarda la lectura.
     * Usa corrutina para insertar en la base de datos sin bloquear el hilo principal.
     */
    fun saveReading() {
        val currentForm = _formState.value
        var hasError = false

        if (currentForm.selectedType == null) {
            _formState.value = currentForm.copy(typeError = "type_required")
            hasError = true
        }

        if (currentForm.value.isBlank()) {
            _formState.value = _formState.value.copy(valueError = "value_required")
            hasError = true
        }

        if (hasError) return

        viewModelScope.launch {
            try {
                val reading = MeterReading(
                    type = currentForm.selectedType!!,
                    value = currentForm.value.toDouble(),
                    date = currentForm.date
                )
                repository.insertReading(reading)
                _uiState.value = _uiState.value.copy(saveSuccess = true)
                resetForm()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = e.message
                )
            }
        }
    }

    /** Elimina una lectura por su identificador */
    fun deleteReading(id: Long) {
        viewModelScope.launch {
            try {
                repository.deleteReading(id)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = e.message
                )
            }
        }
    }

    /** Reinicia el formulario a su estado inicial */
    fun resetForm() {
        _formState.value = FormState()
    }

    /** Limpia el indicador de guardado exitoso */
    fun clearSaveSuccess() {
        _uiState.value = _uiState.value.copy(saveSuccess = false)
    }

    /** Limpia el mensaje de error */
    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    /**
     * Factory para crear el ViewModel con dependencias.
     * Implementa el patrón de inyección manual de dependencias.
     */
    class Factory(private val repository: MeterReadingRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MeterViewModel::class.java)) {
                return MeterViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}