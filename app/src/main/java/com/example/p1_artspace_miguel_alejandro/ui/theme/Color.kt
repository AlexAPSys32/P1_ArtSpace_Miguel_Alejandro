package com.example.p1_artspace_miguel_alejandro.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// ---------- Modo oscuro ----------
val PrimaryDark = Color(0xFF14161C)
val OnPrimaryDark = Color(0xFF1A1A1D)
val TertiaryDark = Color(0xFF1E222B)
val BackgroundDark = Color(0xFF0A0B0F)
val OnBackgroundDark = Color(0xFFF2F2F2)
val SurfaceDark = Color(0xFF1A1A1D)
val OnSurfaceDark = Color(0xFFF2F2F2)

// ---------- Modo claro ----------
val PrimaryLight = Color(0xFFDADDE2)
val OnPrimaryLight = Color.White
val TertiaryLight = Color(0xFFC2C7CF)
val BackgroundLight = Color(0xFFEEEFF1)
val OnBackgroundLight = Color(0xFF1A1A1D)
val SurfaceLight = Color.White
val OnSurfaceLight = Color(0xFF1A1A1D)

// ---------- General ----------
val Graphite = Color(0xFF242731)
val GraphiteLight = Color(0xFF4A515D)
val SoftWhite = Color(0xFFF2EBDD)
val GoldBrush = Brush.linearGradient(
    listOf(
        Color(0xFFF6E7B4), // reflejo
        Color(0xFFC9A961), // tono medio
        Color(0xFFF6E7B4)  // reflejo
    )
)