package com.vs.wintermagicseries.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


private val LightColorScheme = lightColorScheme(
    primary = ButtonPrimary,
    secondary = Accent,
    background = Color.White,
    surface = SurfaceBG,
    onPrimary = TextPrimaryWhite,
    onSecondary = TextPrimaryDark,
    onBackground =TextPrimaryDark,
    onSurface = TextPrimaryDark,
)

@Composable
fun WinterMagicSeriesTheme(

    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}