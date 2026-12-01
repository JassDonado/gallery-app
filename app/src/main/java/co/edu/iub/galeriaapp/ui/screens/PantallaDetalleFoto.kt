package co.edu.iub.galeriaapp.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import co.edu.iub.galeriaapp.ui.components.*
import co.edu.iub.galeriaapp.ui.state.GaleriaUiState

@Composable
fun PantallaDetalleFoto(
    estado: GaleriaUiState, volver: () -> Unit, seleccionar: (Int) -> Unit,
    mostrarInfo: (Boolean) -> Unit
) {
    val indice = estado.fotoSeleccionadaIndex
    val foto = estado.fotos.getOrNull(indice)
    if (foto == null) return
    val carrusel = rememberLazyListState(initialFirstVisibleItemIndex = indice)
    LaunchedEffect(indice) {
        if (carrusel.layoutInfo.visibleItemsInfo.none { it.index == indice }) carrusel.scrollToItem(indice)
    }
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = volver) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver") }
            Text(foto.nombre, Modifier.weight(1f).padding(end = 16.dp),
                maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleMedium)
        }
        Image(painterResource(foto.imagenRes), foto.nombre, Modifier.fillMaxWidth().weight(1f), contentScale = ContentScale.Fit)
        LazyRow(state = carrusel, horizontalArrangement = Arrangement.spacedBy(4.dp),
            contentPadding = PaddingValues(8.dp)) {
            itemsIndexed(estado.fotos, key = { _, item -> item.id }) { i, item ->
                val activa = i == indice
                val borde = if (activa) Modifier.border(3.dp, MaterialTheme.colorScheme.primary) else Modifier
                Image(painterResource(item.imagenRes), item.nombre, Modifier.size(60.dp).then(borde)
                    .selectable(selected = activa, onClick = { seleccionar(i) }),
                    contentScale = ContentScale.Crop)
            }
        }
        BarraAccionesDetalle { mostrarInfo(true) }
    }
    if (estado.mostrarInfoSheet) PanelInformacionFoto(foto) { mostrarInfo(false) }
}
