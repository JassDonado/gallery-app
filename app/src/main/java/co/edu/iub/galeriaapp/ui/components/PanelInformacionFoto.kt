package co.edu.iub.galeriaapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.galeriaapp.domain.model.FotoItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PanelInformacionFoto(foto: FotoItem, cerrar: () -> Unit) {
    ModalBottomSheet(onDismissRequest = cerrar) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Información", style = MaterialTheme.typography.headlineSmall)
            listOf("Archivo" to foto.nombre, "Fotografía" to foto.credito,
                "Resolución" to foto.resolucion, "Tamaño" to foto.tamano,
                "Carpeta" to foto.carpeta).forEach { (titulo, valor) ->
                Column {
                    Text(titulo, style = MaterialTheme.typography.labelMedium)
                    Text(valor, style = MaterialTheme.typography.bodyLarge)
                }
            }
            TextButton(onClick = cerrar) { Text("Cerrar") }
        }
    }
}
