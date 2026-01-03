package com.vs.wintermagicseries.santaclapPiano

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import com.vs.wintermagicseries.R
import com.vs.wintermagicseries.ui.theme.bgForPiano
import com.vs.wintermagicseries.ui.theme.keyHover
import com.vs.wintermagicseries.ui.theme.titleForPiano
import kotlinx.coroutines.delay

@Composable
fun PianoScreen() {
    val context = LocalContext.current
    val pianoBitmapleft = context.getDrawable(R.drawable.left_decor)!!.toBitmap().asImageBitmap()
    val pianoBitmapright = context.getDrawable(R.drawable.right_decor)!!.toBitmap().asImageBitmap()
    var activeKeyIndex by remember { mutableStateOf(-1) }

    LaunchedEffect(activeKeyIndex) {
        if (activeKeyIndex != -1) {
            delay(1000)
            activeKeyIndex = -1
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

        var pressedKeyIndex by remember { mutableStateOf(-1) }

        val totalKeys = 7
        val keyImage = painterResource(id = R.drawable.key2) // Your asset
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .width(559.dp)
                .height(223.dp)
                .background(Color.Black, RoundedCornerShape(12.dp))
                .padding(2.dp) // The outer border thickness
        ) {
            Row(
                modifier = Modifier

                    .height(223.dp)

            ) {
                repeat(7) { index ->
                    Box(
                        modifier = Modifier
                            .wrapContentWidth().height(223.dp)
                            .clickable { activeKeyIndex = index }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.key2),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.FillBounds
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        // The Blue Highlight Overlay
                        if (activeKeyIndex == index) {
                            Spacer(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        brush = keyHover
                                    )
                            )
                        }
                    }

                    // The 1dp Gap
                    if (index < 6) Spacer(modifier = Modifier.width(1.dp))
                }

            }

            val keyWidth = 32.dp
            val blackKeyIndexes = listOf(0, 1, 3, 4, 5) // Positions after which a black key appears

            blackKeyIndexes.forEach { i ->
                Box(
                    modifier = Modifier
                        .width(keyWidth).height(223.dp)
                        .clickable { }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.sharp_key),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.FillBounds
                    )


                }


            }

        }
    }
}



