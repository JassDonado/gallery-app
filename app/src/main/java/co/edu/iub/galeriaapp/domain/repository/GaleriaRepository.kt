package co.edu.iub.galeriaapp.domain.repository

import co.edu.iub.galeriaapp.domain.model.FotoItem

interface GaleriaRepository {
    suspend fun obtenerFotos(): List<FotoItem>
}
