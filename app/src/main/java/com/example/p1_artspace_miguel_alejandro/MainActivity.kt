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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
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
    var posicion by remember { mutableStateOf(0) }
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
fun ButtonsRow(modifier: Modifier = Modifier, posMod: Int) {
    var sig: Int = posMod

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        GalleryButton(
            text = "Primera",
            onClick = {0},
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = "Anterior",
            onClick = {sig--},
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = "Siguiente",
            onClick = {sig++},
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = "Última",
            onClick = {5},
            modifier = Modifier.weight(1f)
        )
    }
}

fun movimiento(posicion: Int, decision: Boolean) {

}

@Composable
fun GalleryButton(
    text: String,
    onClick: () -> Int,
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