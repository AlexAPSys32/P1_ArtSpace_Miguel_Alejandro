package com.example.p1_artspace_miguel_alejandro.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.p1_artspace_miguel_alejandro.R

val Montserrat = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.Normal),
    Font(R.font.montserrat_medium, FontWeight.Medium),
    Font(R.font.montserrat_semibold, FontWeight.SemiBold)
)

private val base = Typography()

val Typography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = Montserrat),
    displayMedium = base.displayMedium.copy(fontFamily = Montserrat),
    displaySmall = base.displaySmall.copy(fontFamily = Montserrat),
    headlineLarge = base.headlineLarge.copy(fontFamily = Montserrat),
    headlineMedium = base.headlineMedium.copy(fontFamily = Montserrat),
    headlineSmall = base.headlineSmall.copy(fontFamily = Montserrat),
    titleLarge = base.titleLarge.copy(fontFamily = Montserrat),
    titleMedium = base.titleMedium.copy(fontFamily = Montserrat),
    titleSmall = base.titleSmall.copy(fontFamily = Montserrat),
    bodyLarge = base.bodyLarge.copy(fontFamily = Montserrat),
    bodyMedium = base.bodyMedium.copy(fontFamily = Montserrat),
    bodySmall = base.bodySmall.copy(fontFamily = Montserrat),
    labelLarge = base.labelLarge.copy(fontFamily = Montserrat),
    labelMedium = base.labelMedium.copy(fontFamily = Montserrat),
    labelSmall = base.labelSmall.copy(fontFamily = Montserrat)
)