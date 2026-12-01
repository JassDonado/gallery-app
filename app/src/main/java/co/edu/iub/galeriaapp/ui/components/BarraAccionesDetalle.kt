package co.edu.iub.galeriaapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BarraAccionesDetalle(verInfo: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
        IconButton(onClick = {}, enabled = true) {
            Icon(Icons.Default.Share, "Compartir")
        }
        IconButton(onClick = verInfo) { Icon(Icons.Default.Info, "Info") }
        IconButton(onClick = {}, enabled = true) {
            Icon(Icons.Default.Delete, "Eliminar")
        }
    }
}
