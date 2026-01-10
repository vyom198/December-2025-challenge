package com.vs.wintermagicseries

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.vs.wintermagicseries.holidayCashbackActivation.HolidayCashBackScreen
import com.vs.wintermagicseries.santaclapPiano.PianoScreen
import com.vs.wintermagicseries.santaclapPiano.PianoViewModel
import com.vs.wintermagicseries.ui.theme.WinterMagicSeriesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WinterMagicSeriesTheme {
               // HolidayCashBackScreen()
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WinterMagicSeriesTheme {

    }
}