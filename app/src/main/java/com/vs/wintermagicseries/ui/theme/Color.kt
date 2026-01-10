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

val titleForPiano = Color(0xFF00369A)
val bgForPiano = Color(0xFFDFE0DF)

val LinearBlue = Brush.horizontalGradient(
    colors = listOf(Color(0xFF346CEE), Color(0xFFA3BFFF))
)

// Or vertical gradient
val LinearBlueVertical = Brush.verticalGradient(
    colors = listOf(Color(0xFF346CEE), Color(0xFFA3BFFF))
)

val keyHover = Brush.verticalGradient(
    colors = listOf(Color(0xFFD0FFFDD9), Color(0xFF88B5F4))
)

val titleforSnowGlobe = Color(0xFF3730A3)
val SnowGlobeBg = Brush.verticalGradient(
    colors = listOf(Color(0xFFE1ECFF), Color(0xFFE0E0FF), Color(0xFFDCBFF9))
)


object AppColors {
    // Primary colors
    val burntSienna = Color(0xFFAD3A25)
    val lightSalmon = Color(0xFFFFBFB4)
     val  lightOrange = Color(0xFFF69C72)
    // Text colors
    val darkBrown = Color(0xFF2C1F04)
    val white = Color(0xFFFFFFFF)
    val warmGray = Color(0xFFBAB4AD)

    // Background colors
    val floralWhite = Color(0xFFFFFAF0)
}


object WinterColors{

    val Green = Color(0xFF244008)
    val Text = Color(0xFF0D1040)
    val StrokeDark = Color(0xFFBFC1E2)
    val FrostyLight = Color(0xFFFCFCFF)

    val goldenEve = Brush.radialGradient(
        listOf(
            Color(0xffD77C20), Color(0xffCA5819), Color(0xff943112)
        )
    )

    val SnowyNight = Brush.radialGradient(
        listOf(
            Color(0xff7D87F4), Color(0xff5A63ED), Color(0xff2746AE)
        )
    )
}