package com.vs.wintermagicseries.snowGlobeShake

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import com.vs.wintermagicseries.R
import com.vs.wintermagicseries.ui.theme.SnowGlobeBg
import com.vs.wintermagicseries.ui.theme.titleForPiano
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.sqrt
import kotlin.random.Random

@Composable
fun SnowGlobe() {
    val snowflakeAnimations = remember { List(100) { Animatable(0f) } }
    val snowflakeDelays = remember { List(100) { Random.nextInt(0, 3001) } }
    var completedCount by remember { mutableIntStateOf(0) }
    val context = LocalContext.current
    var isSnowing by remember { mutableStateOf(false) }
    val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    val sensor: Sensor? = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    val snowflakeBitmap = context.getDrawable( R.drawable.ice_falling)!!.toBitmap().asImageBitmap()
    val snowflakes = remember {
        List(100) {
            Snowflake(
                xPercent = Random.nextFloat(),
                size = Random.nextFloat() * 5f + 1f,
                isDot = Random.nextBoolean()
            )
        }
    }

    LaunchedEffect(isSnowing) {
        if (isSnowing) {
            completedCount = 0
            snowflakeAnimations.forEachIndexed { index, animatable ->
                launch {
                    animatable.snapTo(0f)
                    delay(snowflakeDelays[index].toLong())
                    animatable.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(3000, easing = LinearEasing)
                    )
                    completedCount++
                }
            }
        }
    }


    val sensorListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent?) {
            event?.let {
                val x = it.values[0]
                val y = it.values[1]
                val z = it.values[2]


                val gForce = sqrt(x * x + y * y + z * z) / SensorManager.GRAVITY_EARTH
                if (gForce > 2.5f) {
                    isSnowing = true


                }
            }
        }
        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }
    DisposableEffect(Unit) {
        sensorManager.registerListener(sensorListener, sensor, SensorManager.SENSOR_DELAY_UI)
        onDispose {
            sensorManager.unregisterListener(sensorListener)
        }
    }

    LaunchedEffect(completedCount) {
        if (completedCount >= snowflakes.size) {
           isSnowing = false
        }
    }


    Column(
        modifier = Modifier.fillMaxSize().background(
            brush = SnowGlobeBg
        ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Winter Magic", style =
            MaterialTheme.typography.titleForPiano,
            color = titleForPiano
        )
        Spacer(modifier = Modifier.height(21.dp))
        Image(painter = painterResource(id = R.drawable.globe),
             modifier = Modifier.drawWithContent{
                 drawContent()
                 val diameter = size.width * 0.831f
                 val bottompadding = diameter * 0.1f
                 val horizontalPadding = (size.width - diameter) / 2

                 val glassRect = Rect(
                     left = horizontalPadding,
                     top = 0f,
                     right = horizontalPadding + diameter,
                     bottom = diameter - bottompadding
                 )
                 val clipPath = Path().apply {
                     addOval(glassRect)
                 }
                 clipPath(clipPath) {
                     if (isSnowing) {
                         snowflakes.forEachIndexed { index , flake ->

                                 val progress = snowflakeAnimations[index].value

                                 val x  = glassRect.left + (flake.xPercent * glassRect.width)
                                 val y = glassRect.top + (progress * glassRect.height)

                                 if (flake.isDot) {
                                     drawCircle(Color.White, radius = flake.size, center = Offset(x, y))
                                 } else {
                                     drawImage(
                                         image = snowflakeBitmap,
                                          topLeft =Offset(x - flake.size / 2, y - flake.size / 2)

                                     )

                                 }

                         }
                     }

                 }

             },
            contentDescription = null,
           )
    }
}

//
//@Preview
//@Composable
//private fun SnowGlobePreview() {
//    SnowGlobe()
//}