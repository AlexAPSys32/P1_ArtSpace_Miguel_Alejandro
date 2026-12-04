/*
 * Práctica P2_ArtSpace
 * Integrantes: Alejandro Aranda, Miguel Sanguña
 */

package com.example.p1_artspace_miguel_alejandro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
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
import androidx.compose.material3.ButtonDefaults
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
import com.example.p1_artspace_miguel_alejandro.ui.theme.GoldBrush
import com.example.p1_artspace_miguel_alejandro.ui.theme.Graphite
import com.example.p1_artspace_miguel_alejandro.ui.theme.GraphiteLight
import com.example.p1_artspace_miguel_alejandro.ui.theme.P1_ArtSpace_Miguel_AlejandroTheme
import com.example.p1_artspace_miguel_alejandro.ui.theme.SoftWhite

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

// Datos de cada foto. Data class sirve para agrupar valores que van juntos.
// image y title no son la imagen ni el texto, sino sus ids de recurso:
// @DrawableRes indica que es un id de res/drawable y @StringRes, un id de res/values/strings.
data class Photo(
    @DrawableRes val image: Int,
    @StringRes val title: Int,
    val year: Int,
)


// Lista con todas las fotos de la galería.
// El orden de la lista es el orden en el que se recorren.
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
    // rememberSaveable: conserva el valor aunque la pantalla se recree (por ejemplo, al girar
    // el móvil). Con remember a secas, volvería a 0.
    // "by": permite leer y escribir currentIndex directamente sin .value.
    var currentIndex by rememberSaveable {
        mutableIntStateOf(0)
    }

    val photo = photos[currentIndex]

    // Columna principal: todo apilado en vertical.
    // background: el degradado usa colores del tema (background, primary y tertiary), por eso
    // cambia solo entre modo claro y oscuro.
    // safeDrawingPadding: deja espacio para la barra de estado, el notch y la barra de navegación.
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.tertiary
                    )
                )
            )
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TitleBar()

        // widthIn limita el ancho a 600dp para que en tablet el contenido no se estire de lado
        // a lado. Tiene que ir antes de fillMaxWidth(); al revés no tiene efecto.
        Column(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 600.dp)
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Contenido principal: foto, información y botones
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
                // Navegación cíclica con el resto (%):
                // - Siguiente: (5 + 1) % 6 = 0 → de la última se pasa a la primera.
                // - Anterior: (0 - 1 + 6) % 6 = 5 → de la primera se pasa a la última.
                // En "anterior" se suma photos.size porque en Kotlin -1 % 6 da -1,
                // que no es un índice válido.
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

// Barra de título: un texto centrado con una línea dorada debajo.
@Composable
fun TitleBar(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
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
                .background(GoldBrush)
        )
    }
}

// Recuadro con la foto. Recibe la imagen y su descripción desde fuera. No guarda estado.
// description se usa como contentDescription: es el texto que lee TalkBack (accesibilidad).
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
                .border(1.5.dp, GoldBrush, shape)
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
                        GraphiteLight,
                        Graphite
                    )
                )
            )
            .border(1.5.dp, GoldBrush, shape)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "$title ($year)",
            fontSize = 20.sp,
            color = SoftWhite,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.imagen, current, total),
            fontWeight = FontWeight.Normal,
            color = SoftWhite,
            fontSize = 14.sp
        )
    }
}


// Fila con los 4 botones. No decide qué hace cada uno: recibe las acciones desde ArtSpaceApp
// y solo se ocupa del aspecto, así el estado vive en un único sitio.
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
        GalleryButton(
            text = stringResource(R.string.primeraBoton),
            onClick = onFirst,
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = stringResource(R.string.anteriorBoton),
            onClick = onPrevious,
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = stringResource(R.string.siguienteBoton),
            onClick = onNext,
            modifier = Modifier.weight(1f)
        )
        GalleryButton(
            text = stringResource(R.string.ultimaBoton),
            onClick = onLast,
            modifier = Modifier.weight(1f)
        )
    }
}

// Botón reutilizable: se usa 4 veces cambiando solo el texto y la acción.
// El contenedor es transparente; el degradado y el borde dorado se pintan con el modifier.
@Composable
fun GalleryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = SoftWhite
        ),
        modifier = modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(GraphiteLight, Graphite)
                )
            )
            .border(1.5.dp, GoldBrush, shape),
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        Text(text = text, maxLines = 1, fontWeight = FontWeight.SemiBold)
    }
}