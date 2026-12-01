package co.edu.iub.galeriaapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import co.edu.iub.galeriaapp.ui.state.GaleriaUiState
import java.text.DateFormat
import java.util.Date

@Composable
fun PantallaGaleria(
    estado: GaleriaUiState, abrirFoto: (Int) -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Text("Galería", style = MaterialTheme.typography.headlineLarge)
            Text(DateFormat.getDateInstance(DateFormat.LONG).format(Date()))
            if (!estado.isLoading) {
                val total = estado.fotos.size
                Text(if (total == 1) "1 foto" else "$total fotos", style = MaterialTheme.typography.labelLarge)
            }
        }
        when {
            estado.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            estado.fotos.isEmpty() -> Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text("No hay fotos para mostrar")
            }
            else -> LazyVerticalGrid(columns = GridCells.Fixed(4),
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)) {
                itemsIndexed(estado.fotos, key = { _, foto -> foto.id }) { indice, foto ->
                    Image(painterResource(foto.imagenRes), foto.nombre,
                        Modifier.fillMaxWidth().aspectRatio(1f).clickable { abrirFoto(indice) },
                        contentScale = ContentScale.Crop)
                }
            }
        }
    }
}
