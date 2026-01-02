package com.vs.wintermagicseries.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val ButtonPrimary = Color(0xFF346CEE)
val ButtonPrimaryDisable = Color(0xFFA3BFFF)


val TextPrimaryDark = Color(0xFF05133E)
val TextPrimaryWhite = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFF4B5563)


val SurfaceBG = Color(0xFFF6F7FF)


val Accent = Color(0xFFF1FF95)


val LinearBlue = Brush.horizontalGradient(
    colors = listOf(Color(0xFF346CEE), Color(0xFFA3BFFF))
)

// Or vertical gradient
val LinearBlueVertical = Brush.verticalGradient(
    colors = listOf(Color(0xFF346CEE), Color(0xFFA3BFFF))
)