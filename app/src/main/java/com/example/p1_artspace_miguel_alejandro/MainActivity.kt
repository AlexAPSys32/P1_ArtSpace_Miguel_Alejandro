/*
 * Práctica P2_ArtSpace
 * Integrantes: Alejandro Aranda, Miguel Sanguña
 */

package com.example.p1_artspace_miguel_alejandro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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

// Datos de cada foto. Data class sirve para agrupar valores que van juntos
// @DrawableRes indica que "image" es el id de una imagen de res/drawable.
data class Photo(
    @DrawableRes val image: Int,
    val title: Int,
    val year: Int,
)


// Lista con todas las fotos de la galería.
// El orden de la lista es el orden en el que se recorren
private val photos = listOf(
    Photo(R.drawable.foto_1, R.string.lamborgini_spider, 2020),
    Photo(R.drawable.foto_2, R.string.porche_911_gt3, 2021),
    Photo(R.drawable.foto_3, R.string.sanrivatti_one, 2022),
    Photo(R.drawable.foto_4, R.string.brabus_800_coupe, 2023),
    Photo(R.drawable.foto_5, R.string.white_porsche_911_gt3, 2024),
    Photo(R.drawable.foto_6, R.string.ares_s1, 2025)
)

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    // ESTADO: posición de la foto actual en la lista (0 = primera).
    // mutableIntStateOf: cuando su valor cambia, Compose vuelve a dibujar la pantalla.
    // rememberSaveable: guarda el valor, así no se pierde al girar el móvil o al hacer otro movimiento sin querer.
    // "by": permite leer y escribir currentIndex directamente sin .value.

    var currentIndex by rememberSaveable {
        mutableIntStateOf(0)
    }

    val photo = photos[currentIndex]

    // Columna principal: todo apilado en vertical
    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TitleBar()

        // widthIn es porque en tablet el contenido no se estira de lado a lado
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 600.dp)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //A partir de aqui se pone en toda la informacion que necesita la app
            PhotoSection(
                imageRes = photo.image,
                description = stringResource(photo.title),
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.height(16.dp))

            PhotoInfo(
                title = stringResource(photo.title),
                year = photo.year,
                current = currentIndex + 1,
                total = photos.size
            )
            Spacer(modifier = Modifier.height(24.dp))

            ButtonsRow(
                onFirst = { currentIndex = 0 },
                // Para hacer el recorrido que sea ciclico, se busca el resto de la posicion actual con el
                // tamaño total, asi cuando llega a 6, el resto es 0 (primera pos) y cuando sea 1, será 5
                // (la ultima pos contando desde 0)
                // Otra manera:
                // onNext = {
                //    currentIndex = if (currentIndex == photos.lastIndex) 0 else currentIndex + 1
                //},
                //onPrevious = {
                //    currentIndex = if (currentIndex == 0) photos.lastIndex else currentIndex - 1
                //}
                onPrevious = { currentIndex = (currentIndex - 1 + photos.size) % photos.size },
                onNext = { currentIndex = (currentIndex + 1) % photos.size },
                onLast = { currentIndex = photos.lastIndex }
            )
        }
    }
}

//Barra de título: un texto centrado con una línea de color debajo.
@Composable
fun TitleBar(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()
        .background(
            Brush.verticalGradient(
                listOf(
                    MaterialTheme.colorScheme.background,
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                )
            )
        )) {
        Text(
            text = stringResource(R.string.galer_a_miguel_alejandro),
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 4.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        // Línea de separación bajo la barra
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp)
                .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.90f))
        )
    }
}

// Recuadro con la foto. Recibe la imagen y su descripción desde fuera. No guarda estado
@Composable
fun PhotoSection(
    @DrawableRes imageRes: Int,
    description: String,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = description,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
                .clip(shape)
                .border(1.dp, MaterialTheme.colorScheme.primary, shape)
        )
    }
}

// Recuadro con el título de la foto, el año y el contador "Imagen n/total".
@Composable
fun PhotoInfo(
    title: String,
    year: Int,
    current: Int,
    total: Int,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.10f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .border(1.dp, MaterialTheme.colorScheme.primary, shape)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "$title ($year)",
            fontSize = 20.sp,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.imagen, current, total),
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp
        )
    }
}


// Fila con los 4 botones.
// Así, la lógica está en un solo sitio y esta función solo se ocupa del aspecto. Más limpio, vamos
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
        GalleryButton(text = stringResource(R.string.primeraBoton), onClick = onFirst, modifier = Modifier.weight(1f))
        GalleryButton(text = stringResource(R.string.anteriorBoton), onClick = onPrevious, modifier = Modifier.weight(1f))
        GalleryButton(text = stringResource(R.string.siguienteBoton), onClick = onNext, modifier = Modifier.weight(1f))
        GalleryButton(text = stringResource(R.string.ultimaBoton), onClick = onLast, modifier = Modifier.weight(1f))
    }
}

// Botón reutilizable: se usa 4 veces cambiando solo el texto y la acción. Misma logica que con el
// carrusel de fotos
@Composable
fun GalleryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        Text(text = text, maxLines = 1, fontWeight = FontWeight.SemiBold)
    }
}