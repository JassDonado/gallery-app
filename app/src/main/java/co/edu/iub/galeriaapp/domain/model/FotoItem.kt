package co.edu.iub.galeriaapp.domain.model



data class FotoItem(
    val id: Long,
    val imagenRes: Int,
    val nombre: String,
    val credito: String,
    val resolucion: String,
    val tamano: String,
    val carpeta: String
)
