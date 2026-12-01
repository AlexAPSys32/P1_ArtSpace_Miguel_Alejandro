/*
 * Práctica P1_ArtSpace
 * Integrantes: NOMBRE 1, NOMBRE 2, NOMBRE 3
 */

package com.example.p1_artspace_miguel_alejandro

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

// Datos de cada foto: imagen (de res/drawable), título y año
data class Photo(
    @DrawableRes val image: Int,
    val title: String,
    val year: Int
)

// TODO: cambia R.drawable.foto_X por el nombre real de tus imágenes, y los títulos y años
private val photos = listOf(
    Photo(R.drawable.foto_1, "Lamborgini spider", 2020),
    Photo(R.drawable.foto_2, "Porche 911 GT3", 2021),
    Photo(R.drawable.foto_3, "Sanrivatti One", 2022),
    Photo(R.drawable.foto_4, "Brabus 800 Coupe", 2023),
    Photo(R.drawable.foto_5, "White Porsche 911 Gt3", 2024),
    Photo(R.drawable.foto_6, "Ares S1", 2025)
)

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    // Índice de la foto actual (0 = primera). rememberSaveable lo conserva al girar la pantalla
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    val photo = photos[currentIndex]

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
            PhotoSection(
                imageRes = photo.image,
                description = photo.title,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.height(16.dp))
            PhotoInfo(
                title = photo.title,
                year = photo.year,
                current = currentIndex + 1,
                total = photos.size
            )
            Spacer(modifier = Modifier.height(24.dp))
            ButtonsRow(
                onFirst = { currentIndex = 0 },
                // Recorrido cíclico: desde la primera, "Anterior" salta a la última
                onPrevious = { currentIndex = (currentIndex - 1 + photos.size) % photos.size },
                // Recorrido cíclico: desde la última, "Siguiente" vuelve a la primera
                onNext = { currentIndex = (currentIndex + 1) % photos.size },
                onLast = { currentIndex = photos.lastIndex }
            )
        }
    }
}

@Composable
fun TitleBar(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "GALERÍA MIGUEL ALEJANDRO",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 2.sp,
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
fun PhotoSection(
    @DrawableRes imageRes: Int,
    description: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .border(2.dp, MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = description,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}

@Composable
fun PhotoInfo(
    title: String,
    year: Int,
    current: Int,
    total: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(2.dp, MaterialTheme.colorScheme.primary)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "$title ($year)",
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Imagen $current/$total",
            fontSize = 14.sp
        )
    }
}

@Composable
fun ButtonsRow(
    onFirst: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onLast: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        GalleryButton(text = "Primera", onClick = onFirst, modifier = Modifier.weight(1f))
        GalleryButton(text = "Anterior", onClick = onPrevious, modifier = Modifier.weight(1f))
        GalleryButton(text = "Siguiente", onClick = onNext, modifier = Modifier.weight(1f))
        GalleryButton(text = "Última", onClick = onLast, modifier = Modifier.weight(1f))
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