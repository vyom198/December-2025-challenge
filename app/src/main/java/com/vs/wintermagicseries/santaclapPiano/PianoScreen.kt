package com.vs.wintermagicseries.santaclapPiano

import android.media.SoundPool
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import androidx.lifecycle.ViewModel
import com.vs.wintermagicseries.R
import com.vs.wintermagicseries.ui.theme.bgForPiano
import com.vs.wintermagicseries.ui.theme.titleForPiano
import kotlinx.coroutines.delay



@Composable
fun PianoScreen(viewModel: PianoViewModel ) {
    val context = LocalContext.current
    val pianoBitmapleft = context.getDrawable(R.drawable.left_decor)!!.toBitmap().asImageBitmap()
    val pianoBitmapright = context.getDrawable(R.drawable.right_decor)!!.toBitmap().asImageBitmap()
    val soundPool = remember {
        SoundPool.Builder()
            .setMaxStreams(7)
            .build()
    }




        DisposableEffect(Unit) {
            onDispose {
                soundPool.release()
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = bgForPiano
                )
                .drawBehind {
                    drawImage(
                        image = pianoBitmapleft,
                        dstOffset = IntOffset(
                            x = (size.width * 0.062f).toInt(),
                            y = (size.height * 0.2f).toInt()
                        )
                    )
                    drawImage(
                        image = pianoBitmapright,
                        dstOffset = IntOffset(
                            x = (size.width * 0.7f).toInt(),
                            (size.height * 0.1f).toInt()
                        )
                    )
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Santa's Piano",
                style = MaterialTheme.typography.titleForPiano,
                color = titleForPiano
            )
            Spacer(modifier = Modifier.height(12.dp))


            Box {

                Row(
                    modifier = Modifier.height(224.dp).width(
                        562.dp
                    ).clip(RoundedCornerShape(22.dp))
                        .background(color = Color(0xff1A1A1A)).padding(start = 4.dp),

                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                   viewModel.sounds.forEach { resId->
                        val  isPressed  = viewModel.pressedKeyId == resId
                        val topColor by animateColorAsState(
                            targetValue = if (isPressed) {
                                Color(0xD9D0FFFD)
                            } else {
                                Color.White.copy(alpha = .85f)
                            },
                            animationSpec = tween(
                                durationMillis = 300,
                                easing = FastOutSlowInEasing
                            ),
                            label = "topColorAnimation"
                        )

                        val bottomColor by animateColorAsState(
                            targetValue = if (isPressed) {
                                Color(0xFF88B5F4)
                            } else {
                                Color.White
                            },
                            animationSpec = tween(
                                durationMillis = 300,
                                easing = FastOutSlowInEasing
                            ),
                            label = "bottomColorAnimation"
                        )
                        Box(
                            modifier = Modifier
                                .width(74.dp)
                                .height(214.dp)
                                .clip(RoundedCornerShape(size = 16.dp))
                                .dropShadow(
                                    RoundedCornerShape(
                                        bottomStart = 16.dp,
                                        bottomEnd = 16.dp,
                                    ),
                                    shadow = androidx.compose.ui.graphics.shadow.Shadow(
                                        radius = 40.dp,
                                        color = Color.Black.copy(alpha = .3f),
                                        offset = DpOffset(x = 0.dp, y = 10.dp)
                                    )
                                )
                                .background(
                                    Brush.linearGradient(
                                        listOf(topColor, bottomColor)
                                    )
                                )
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null,
                                    onClick =  {
                                     viewModel.pressedKeyId = resId
                                        viewModel.playSound(resId)
                                    }
                                )
                        )
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(48.dp),
                    modifier = Modifier.padding(start = 68.dp)
                ) {
                    repeat(6) {
                        Box(
                            modifier = Modifier
                                .width(32.dp)
                                .height(120.dp)
                                .clip(
                                    RoundedCornerShape(
                                        bottomStart = 16.dp,
                                        bottomEnd = 16.dp,
                                    )
                                )
                                .dropShadow(
                                    CircleShape,
                                    shadow = androidx.compose.ui.graphics.shadow.Shadow(
                                        radius = 16.dp,
                                        color = Color.Black.copy(alpha = .25f),
                                        offset = DpOffset(x = 0.dp, y = 16.dp)
                                    )
                                )
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            Color(0xff121212),
                                            Color(0xff232323),
                                        )
                                    )
                                )
                        )
                    }
                }

            }
        }

    }








