package com.example.p1_artspace_miguel_alejandro

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// TODO: cambia ArtSpaceTheme por el nombre del tema de tu proyecto (carpeta ui.theme)
import com.example.p1_artspace_miguel_alejandro.ui.theme.P1_ArtSpace_Miguel_AlejandroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            P1_ArtSpace_Miguel_AlejandroTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

/**
 * Pantalla completa. Estructura:
 * 1. Barra de título
 * 2. Foto
 * 3. Título (año) + "Imagen n/total"
 * 4. Botones
 */
@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    // TODO: aquí irá el estado (índice de la imagen actual) y la lista de imágenes

    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TitleBar()

        // widthIn(max = 600.dp): en tablet el contenido no se estira de lado a lado
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 600.dp)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PhotoSection(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.height(16.dp))
            PhotoInfo()
            Spacer(modifier = Modifier.height(24.dp))
            ButtonsRow()
        }
    }
}

@Composable
fun TitleBar(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "GALERÍA NOMBRE NOMBRE",
            fontSize = 20.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        // Línea de separación bajo la barra
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(MaterialTheme.colorScheme.tertiary)
        )
    }
}

@Composable
fun PhotoSection(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .border(2.dp, MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        // TODO: sustituir por Image(painter = painterResource(...), contentDescription = ...)
        Text(text = "FOTO")
    }
}

@Composable
fun PhotoInfo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(2.dp, MaterialTheme.colorScheme.primary)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // TODO: título y año de la foto actual
        Text(
            text = "Título de la foto (año)",
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        // TODO: número de imagen actual / total
        Text(
            text = "Imagen 1/6",
            fontSize = 14.sp
        )
    }
}

@Composable
fun ButtonsRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        GalleryButton(
            text = "Primera",
            onClick = { /* TODO: ir a la primera imagen */ },
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = "Anterior",
            onClick = { /* TODO: imagen anterior (cíclico) */ },
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = "Siguiente",
            onClick = { /* TODO: imagen siguiente (cíclico) */ },
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = "Última",
            onClick = { /* TODO: ir a la última imagen */ },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun GalleryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        Text(text = text, maxLines = 1)
    }
}

// Tres previews para comprobar a la vez: móvil, modo oscuro y tablet
@Preview(showBackground = true, name = "Móvil")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Oscuro"
)
@Preview(showBackground = true, device = Devices.TABLET, name = "Tablet")
@Composable
fun ArtSpaceAppPreview() {
    P1_ArtSpace_Miguel_AlejandroTheme {
        ArtSpaceApp()
    }
}