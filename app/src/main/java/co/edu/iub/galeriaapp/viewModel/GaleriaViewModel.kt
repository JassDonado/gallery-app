package co.edu.iub.galeriaapp.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.galeriaapp.domain.usecase.ObtenerFotosUseCase
import co.edu.iub.galeriaapp.ui.state.GaleriaUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GaleriaViewModel @Inject constructor(
    private val obtenerFotos: ObtenerFotosUseCase,
    private val guardado: SavedStateHandle
) : ViewModel() {
    var uiState by mutableStateOf(GaleriaUiState())
        private set
    init {
        cargarFotos()
    }

    private fun cargarFotos() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val fotos = obtenerFotos()
            val id = guardado.get<Long>("fotoId")
            val indice = fotos.indexOfFirst { it.id == id }.coerceAtLeast(0)
            uiState = uiState.copy(fotos = fotos, fotoSeleccionadaIndex = indice, isLoading = false)
        }
    }

    fun seleccionarFoto(index: Int) {
        val foto = uiState.fotos.getOrNull(index) ?: return
        guardado["fotoId"] = foto.id
        uiState = uiState.copy(fotoSeleccionadaIndex = index, mostrarInfoSheet = false)
    }

    fun restaurarSeleccion(index: Int) {
        if (!guardado.contains("fotoId")) seleccionarFoto(index)
    }

    fun toggleMostrarInfo(mostrar: Boolean) {
        uiState = uiState.copy(mostrarInfoSheet = mostrar)
    }
}
