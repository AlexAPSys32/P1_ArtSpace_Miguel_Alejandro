package com.example.p1_artspace_miguel_alejandro.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.p1_artspace_miguel_alejandro.R

//Se añade una nueva fuente para decorar mejor la página
val Montserrat = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.Normal),
    Font(R.font.montserrat_medium, FontWeight.Medium),
    Font(R.font.montserrat_semibold, FontWeight.SemiBold)
)

private val base = Typography()

val Typography = Typography(
    // Estilo por defecto de los Text: título de la barra, título de la foto con año e "Imagen n/total"
    bodyLarge = base.bodyLarge.copy(fontFamily = Montserrat),
    // Estilo del texto dentro de los botones
    labelLarge = base.labelLarge.copy(fontFamily = Montserrat)
)