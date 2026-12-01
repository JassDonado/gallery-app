package co.edu.iub.galeriaapp.ui.state

import co.edu.iub.galeriaapp.domain.model.FotoItem

data class GaleriaUiState(
    val isLoading: Boolean = false,
    val fotos: List<FotoItem> = emptyList(),
    val fotoSeleccionadaIndex: Int = 0,
    val mostrarInfoSheet: Boolean = false
)
