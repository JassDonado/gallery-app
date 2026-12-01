package co.edu.iub.galeriaapp.domain.usecase

import co.edu.iub.galeriaapp.domain.repository.GaleriaRepository
import javax.inject.Inject

class ObtenerFotosUseCase @Inject constructor(private val repository: GaleriaRepository) {
    suspend operator fun invoke() = repository.obtenerFotos()
}
