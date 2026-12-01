package co.edu.iub.galeriaapp.data.repository

import co.edu.iub.galeriaapp.R
import co.edu.iub.galeriaapp.domain.model.FotoItem
import co.edu.iub.galeriaapp.domain.repository.GaleriaRepository
import javax.inject.Inject

class GaleriaRepositoryImpl @Inject constructor() : GaleriaRepository {
    // este modulo extrae los archivos del drawable
    override suspend fun obtenerFotos(): List<FotoItem> = listOf(
        FotoItem(1, R.drawable.astronauta, "astronauta.png", "NASA", "512 × 512 px", "791,6 KB", "res/drawable"),
        FotoItem(2, R.drawable.despegue, "despegue.jpg", "SpaceX", "640 × 427 px", "112,5 KB", "res/drawable"),
        FotoItem(3, R.drawable.cafe, "cafe.png", "Rachel Michetti", "600 × 400 px", "466,7 KB", "res/drawable"),
        FotoItem(4, R.drawable.gata, "gata.png", "Stefan van der Walt", "451 × 300 px", "240,5 KB", "res/drawable"),
        FotoItem(5, R.drawable.fotografo, "fotografo.png", "Lav Varshney", "512 × 512 px", "139,5 KB", "res/drawable"),
        FotoItem(6, R.drawable.galaxias, "galaxias.jpg", "NASA", "1000 × 872 px", "527,9 KB", "res/drawable"),
        FotoItem(7, R.drawable.monedas, "monedas.png", "Brooklyn Museum", "384 × 303 px", "75,8 KB", "res/drawable"),
        FotoItem(8, R.drawable.luna, "luna.png", "Colección scikit-image", "512 × 512 px", "50,2 KB", "res/drawable"),
        FotoItem(9, R.drawable.ladrillos, "ladrillos.png", "CC0Textures", "512 × 512 px", "106,6 KB", "res/drawable"),
        FotoItem(10, R.drawable.reloj, "reloj.png", "Stefan van der Walt", "400 × 300 px", "58,8 KB", "res/drawable"),
        FotoItem(11, R.drawable.cesped, "cesped.png", "linolafett", "512 × 512 px", "217,9 KB", "res/drawable"),
        FotoItem(12, R.drawable.grava, "grava.png", "CC0Textures", "512 × 512 px", "194,2 KB", "res/drawable")
    )
}
