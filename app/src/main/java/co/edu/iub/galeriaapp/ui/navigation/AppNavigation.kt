package co.edu.iub.galeriaapp.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import co.edu.iub.galeriaapp.ui.screens.*
import co.edu.iub.galeriaapp.viewModel.GaleriaViewModel

@Composable
fun AppNavigation(modelo: GaleriaViewModel) {
    val nav = rememberNavController()
    val estado = modelo.uiState
    Scaffold { margen ->
        NavHost(nav, startDestination = "galeria", modifier = Modifier.padding(margen)) {
            composable("galeria") {
                PantallaGaleria(estado) { indice ->
                    modelo.seleccionarFoto(indice)
                    nav.navigate("detalle/$indice")
                }
            }
            composable("detalle/{fotoIndex}", arguments = listOf(navArgument("fotoIndex") {
                type = NavType.IntType
            })) { entrada ->
                LaunchedEffect(estado.isLoading, estado.fotos) {
                    if (!estado.isLoading && estado.fotos.isEmpty()) {
                        nav.popBackStack()
                    } else if (estado.fotos.isNotEmpty()) {
                        modelo.restaurarSeleccion(entrada.arguments?.getInt("fotoIndex") ?: 0)
                    }
                }
                PantallaDetalleFoto(estado, { nav.popBackStack() }, modelo::seleccionarFoto,
                    modelo::toggleMostrarInfo)
            }
        }
    }
}
